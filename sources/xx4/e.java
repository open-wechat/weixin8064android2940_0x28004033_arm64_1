package xx4;

import android.content.Context;
import android.net.Uri;
import ap.i;
import b32.a1;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.chatting.gallery.g0;
import gl.d4;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;
import pp2.f5;

/* loaded from: classes3.dex */
public final class e implements g0 {
    public final boolean b(String str) {
        String str2 = "";
        try {
            String queryParameter = Uri.parse(str).getQueryParameter(d4.COL_USERNAME);
            if (queryParameter != null) {
                str2 = queryParameter;
            }
        } catch (UnsupportedOperationException unused) {
        }
        return str2.length() > 0;
    }

    public final boolean f(String str) {
        String str2 = "";
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("feedid");
            if (queryParameter != null) {
                str2 = queryParameter;
            }
        } catch (UnsupportedOperationException unused) {
        }
        return str2.length() > 0;
    }

    public final String l(SourceImgInfo sourceImgInfo) {
        if (sourceImgInfo == null) {
            return "";
        }
        String str = sourceImgInfo.f67117d;
        if (f(str)) {
            String string = a3.f181960a.getString(R.string.ndz);
            o.f(string, "getString(...)");
            return string;
        }
        if (!b(str)) {
            return "";
        }
        String string2 = a3.f181960a.getString(R.string.f47222ne1);
        o.f(string2, "getString(...)");
        return string2;
    }

    public void n(SourceImgInfo sourceImgInfo) {
        if (sourceImgInfo != null) {
            m mVarC = n0.c(f5.class);
            o.f(mVarC, "getService(...)");
            a1 a1Var = a1.f11528a;
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            a1Var.n(context, sourceImgInfo.f67117d, true);
        }
    }

    public boolean o(SourceImgInfo sourceImgInfo) {
        o.g(sourceImgInfo, "sourceImgInfo");
        m mVarC = n0.c(f5.class);
        o.f(mVarC, "getService(...)");
        m mVarC2 = n0.c(i.class);
        o.f(mVarC2, "getService(...)");
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((g) ((n) a20.Yb).getValue()).p()).booleanValue() && sourceImgInfo.f67118e == 12) {
            String str = sourceImgInfo.f67117d;
            if (f(str) || b(str)) {
                return true;
            }
        }
        return false;
    }
}
