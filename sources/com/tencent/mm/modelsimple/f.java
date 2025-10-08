package com.tencent.mm.modelsimple;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes7.dex */
public class f {
    public BindWordingContent a(String str) throws XmlPullParserException, IOException {
        String text;
        String name = "";
        BindWordingContent bindWordingContent = new BindWordingContent("", "");
        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
            if (eventType == 2) {
                name = xmlPullParserNewPullParser.getName();
            } else if (eventType == 4 && (text = xmlPullParserNewPullParser.getText()) != null && text.trim().length() > 0) {
                String strTrim = text.trim();
                if (name.equalsIgnoreCase(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
                    bindWordingContent.f67135d = strTrim;
                } else if (name.equalsIgnoreCase(MimeTypes.BASE_TYPE_TEXT)) {
                    bindWordingContent.f67136e = strTrim;
                } else if (name.equalsIgnoreCase("type")) {
                    try {
                        bindWordingContent.f67137f = Integer.valueOf(strTrim);
                    } catch (Exception unused) {
                        bindWordingContent.f67137f = 0;
                    }
                }
            }
        }
        return bindWordingContent;
    }
}
