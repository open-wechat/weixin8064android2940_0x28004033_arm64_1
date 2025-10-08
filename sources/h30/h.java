package h30;

import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.vfs.r6;
import java.util.UUID;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final r6 f258636a;

    /* renamed from: b, reason: collision with root package name */
    public String f258637b;

    /* renamed from: c, reason: collision with root package name */
    public int f258638c;

    /* renamed from: d, reason: collision with root package name */
    public int f258639d;

    /* renamed from: e, reason: collision with root package name */
    public String f258640e;

    /* renamed from: f, reason: collision with root package name */
    public long f258641f;

    /* renamed from: g, reason: collision with root package name */
    public String f258642g;

    /* renamed from: h, reason: collision with root package name */
    public int f258643h;

    /* renamed from: i, reason: collision with root package name */
    public final int f258644i;

    /* renamed from: j, reason: collision with root package name */
    public final int f258645j;

    /* renamed from: k, reason: collision with root package name */
    public Uri f258646k;

    /* renamed from: l, reason: collision with root package name */
    public j f258647l;

    public h(r6 preBuildFolder) {
        o.g(preBuildFolder, "preBuildFolder");
        this.f258636a = preBuildFolder;
        String string = UUID.randomUUID().toString();
        o.f(string, "toString(...)");
        this.f258637b = string;
        this.f258640e = "";
        this.f258642g = "";
        this.f258644i = R.drawable.bzt;
        this.f258645j = -1;
    }

    public String toString() {
        return "PreBuildParams(source=" + this.f258638c + ", rotateCount=" + this.f258639d + ", imgId='" + this.f258641f + "' imgPath='" + this.f258640e + "', toUserName='" + this.f258642g + "', compressType=" + this.f258643h + ", resId=" + this.f258644i + ", backgroundColor=" + this.f258645j + ')';
    }
}
