package s54;

import android.content.Context;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class h implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f352020a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f352021b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f352022c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b64.f f352023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352024e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f352025f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f352026g;

    public h(Context context, ImageView imageView, String str, b64.f fVar, String str2, String str3, int i16) {
        this.f352020a = context;
        this.f352021b = imageView;
        this.f352022c = str;
        this.f352023d = fVar;
        this.f352024e = str2;
        this.f352025f = str3;
        this.f352026g = i16;
    }

    public void a() {
        m2.j("MicroMsg.TextStatus.StatusImgHandler", "begin download ori pic", null);
        u uVar = u.f352096a;
        Context context = this.f352020a;
        ImageView imageView = this.f352021b;
        String str = this.f352022c;
        b64.f fVar = this.f352023d;
        String str2 = this.f352024e;
        String str3 = this.f352025f;
        kotlin.jvm.internal.o.d(str3);
        uVar.b(context, imageView, str, fVar, str2, str3, null, this.f352026g, false);
    }
}
