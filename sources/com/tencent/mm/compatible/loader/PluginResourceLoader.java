package com.tencent.mm.compatible.loader;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes11.dex */
public class PluginResourceLoader extends Resources {
    public final Drawable a(TypedValue typedValue, int i16) throws XmlPullParserException, IOException {
        try {
            try {
                throw null;
            } catch (Exception unused) {
                CharSequence charSequence = typedValue.string;
                if (charSequence == null || !charSequence.toString().endsWith(".xml")) {
                    throw null;
                }
                typedValue.string.toString();
                try {
                    throw null;
                } catch (Exception e16) {
                    m2.n("MicroMsg.PluginResourceLoader", e16, "", new Object[0]);
                    Drawable.createFromXml(this, null);
                    throw null;
                }
            }
        } catch (Exception unused2) {
            throw null;
        }
    }

    public Drawable loadDrawable(TypedValue typedValue, int i16) throws XmlPullParserException, IOException {
        a(typedValue, i16);
        throw null;
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i16, TypedValue typedValue) throws Resources.NotFoundException {
        InputStream inputStreamOpenRawResource;
        getValue(i16, typedValue, true);
        try {
            inputStreamOpenRawResource = super.openRawResource(i16, typedValue);
        } catch (Exception unused) {
            inputStreamOpenRawResource = null;
        }
        if (inputStreamOpenRawResource != null) {
            return inputStreamOpenRawResource;
        }
        throw null;
    }

    public Drawable loadDrawable(TypedValue typedValue, int i16, boolean z16) throws XmlPullParserException, IOException {
        a(typedValue, i16);
        throw null;
    }
}
