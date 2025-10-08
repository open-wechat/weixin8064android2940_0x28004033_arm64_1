package pa4;

import com.tencent.mm.plugin.updater.xlabupdater.DialogDownloadUI;
import wq4.c96;

/* loaded from: classes9.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogDownloadUI f326170d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(DialogDownloadUI dialogDownloadUI) {
        super(0);
        this.f326170d = dialogDownloadUI;
    }

    @Override // di5.a
    public Object invoke() {
        c96 c96Var = new c96();
        c96Var.fromJson(this.f326170d.getIntent().getStringExtra("x_dialoginfo"));
        return c96Var;
    }
}
