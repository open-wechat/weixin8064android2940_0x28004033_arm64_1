package org.chromium.net.apihelpers;

import java.text.ParseException;
import java.util.AbstractMap;
import java.util.Map;

/* loaded from: classes8.dex */
final class ContentTypeParametersParser {
    private static final String TOKEN_ALLOWED_SPECIAL_CHARS = "!#$%&'*+-.^_`|~";
    private int mCurrentPosition;
    private final String mHeaderValue;

    public static class ContentTypeParametersParserException extends ParseException {
        public ContentTypeParametersParserException(String str, int i16) {
            super(str, i16);
        }
    }

    public ContentTypeParametersParser(String str) {
        this.mHeaderValue = str;
        int iIndexOf = str.indexOf(59);
        this.mCurrentPosition = iIndexOf != -1 ? iIndexOf + 1 : str.length();
    }

    private void advance() throws ContentTypeParametersParserException {
        if (!hasMore()) {
            throw new ContentTypeParametersParserException("End of header reached", this.mCurrentPosition);
        }
        this.mCurrentPosition++;
    }

    private char currentChar() throws ContentTypeParametersParserException {
        if (hasMore()) {
            return this.mHeaderValue.charAt(this.mCurrentPosition);
        }
        throw new ContentTypeParametersParserException("End of header reached", this.mCurrentPosition);
    }

    private String getNextQuotedString() throws ContentTypeParametersParserException {
        int i16 = this.mCurrentPosition;
        if (currentChar() != '\"') {
            throw new ContentTypeParametersParserException("Not a quoted string: expected \" at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
        }
        advance();
        StringBuilder sb6 = new StringBuilder();
        while (true) {
            boolean z16 = false;
            while (hasMore()) {
                if (z16) {
                    if (!isQuotedPairChar(currentChar())) {
                        throw new ContentTypeParametersParserException("Invalid character at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
                    }
                    sb6.append(currentChar());
                    advance();
                } else {
                    if (currentChar() == '\"') {
                        advance();
                        return sb6.toString();
                    }
                    if (currentChar() == '\\') {
                        advance();
                        z16 = true;
                    } else {
                        if (!isQdtextChar(currentChar())) {
                            throw new ContentTypeParametersParserException("Invalid character at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
                        }
                        sb6.append(currentChar());
                        advance();
                    }
                }
            }
            throw new ContentTypeParametersParserException("Unterminated quoted string at " + i16 + ": [" + this.mHeaderValue + "]", i16);
        }
    }

    private String getNextToken() throws ContentTypeParametersParserException {
        int i16 = this.mCurrentPosition;
        while (hasMore() && isTokenCharacter(currentChar())) {
            advance();
        }
        int i17 = this.mCurrentPosition;
        if (i16 != i17) {
            return this.mHeaderValue.substring(i16, i17);
        }
        throw new ContentTypeParametersParserException("Token not found at position " + i16 + ": [" + this.mHeaderValue + "]", i16);
    }

    private static boolean isAscii(char c16) {
        return c16 >= 0 && c16 <= '\u007f';
    }

    private static boolean isQdtextChar(char c16) {
        return (c16 == '\\' || c16 == '\"' || !isQuotedPairChar(c16)) ? false : true;
    }

    private static boolean isQuotedPairChar(char c16) {
        return isWhitespace(c16) || ('!' <= c16 && c16 <= '\u00ff' && c16 != '\u007f');
    }

    private static boolean isTokenCharacter(char c16) {
        return isAscii(c16) && (Character.isLetterOrDigit(c16) || TOKEN_ALLOWED_SPECIAL_CHARS.indexOf(c16) != -1);
    }

    private static boolean isWhitespace(char c16) {
        return c16 == '\t' || c16 == ' ';
    }

    private void optionallySkipWhitespace() throws ContentTypeParametersParserException {
        while (hasMore() && isWhitespace(currentChar())) {
            advance();
        }
    }

    public Map.Entry<String, String> getNextParameter() throws ContentTypeParametersParserException {
        optionallySkipWhitespace();
        String nextToken = getNextToken();
        if (currentChar() != '=') {
            throw new ContentTypeParametersParserException("Invalid parameter format: expected = at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
        }
        advance();
        String nextQuotedString = currentChar() == '\"' ? getNextQuotedString() : getNextToken();
        optionallySkipWhitespace();
        if (hasMore()) {
            if (currentChar() != ';') {
                throw new ContentTypeParametersParserException("Invalid parameter format: expected ; at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
            }
            advance();
        }
        return new AbstractMap.SimpleEntry(nextToken, nextQuotedString);
    }

    public boolean hasMore() {
        return this.mCurrentPosition < this.mHeaderValue.length();
    }
}
