package com.eclipsesource.mmv8;

/* loaded from: classes8.dex */
public abstract class V8ScriptException extends V8RuntimeException {
    private final int contextTag;
    private final int endColumn;
    private final String fileName;
    private final String jsMessage;
    private final String jsStackTrace;
    private final int lineNumber;
    private final String sourceLine;
    private final int startColumn;

    public V8ScriptException(int i16, String str, int i17, String str2, String str3, int i18, int i19, String str4, Throwable th6) {
        this.contextTag = i16;
        this.fileName = str;
        this.lineNumber = i17;
        this.jsMessage = str2;
        this.sourceLine = str3;
        this.startColumn = i18;
        this.endColumn = i19;
        this.jsStackTrace = str4;
        if (th6 != null) {
            initCause(th6);
        }
    }

    private char[] createCharSequence(int i16, char c16) {
        char[] cArr = new char[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            cArr[i17] = c16;
        }
        return cArr;
    }

    private String createJSStackDetails() {
        if (this.jsStackTrace == null) {
            return "";
        }
        return "\n" + this.jsStackTrace;
    }

    private String createMessageDetails() {
        StringBuilder sb6 = new StringBuilder();
        String str = this.sourceLine;
        if (str != null && !str.isEmpty()) {
            sb6.append('\n');
            sb6.append(this.sourceLine);
            sb6.append('\n');
            int i16 = this.startColumn;
            if (i16 >= 0) {
                sb6.append(createCharSequence(i16, ' '));
                sb6.append(createCharSequence(this.endColumn - this.startColumn, '^'));
            }
        }
        return sb6.toString();
    }

    private String createMessageLine() {
        return this.fileName + ":" + this.lineNumber + ": " + this.jsMessage;
    }

    public int getContextTag() {
        return this.contextTag;
    }

    public int getEndColumn() {
        return this.endColumn;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getJSMessage() {
        return this.jsMessage;
    }

    public String getJSStackTrace() {
        return this.jsStackTrace;
    }

    public int getLineNumber() {
        return this.lineNumber;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return createMessageLine();
    }

    public String getSourceLine() {
        return this.sourceLine;
    }

    public int getStartColumn() {
        return this.startColumn;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return createMessageLine() + createMessageDetails() + createJSStackDetails() + "\n" + getClass().getName();
    }
}
