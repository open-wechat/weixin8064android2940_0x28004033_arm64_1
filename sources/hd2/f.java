package hd2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: c */
    public static final e f260623c = new e(null);

    /* renamed from: a */
    public final String f260624a;

    /* renamed from: b */
    public final boolean f260625b;

    public f(String str, oh5.l lVar, HashMap map, g gVar, boolean z16, kotlin.jvm.internal.i iVar) {
        this.f260624a = str;
        this.f260625b = z16;
    }

    public final boolean a(WxUdrResource wxUdrResource) {
        m2.j("LiveUdrResource", "checkInnerVersion " + this, null);
        m2.j("LiveUdrResource", "checkInnerVersion true", null);
        return true;
    }

    public String toString() {
        return "resourceName:" + this.f260624a + ", isNeedUnZip: " + this.f260625b + "\uff0c innerVersion:null, params:" + ((String) null);
    }
}
