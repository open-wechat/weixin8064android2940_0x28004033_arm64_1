package p95;

import androidx.appcompat.app.AppCompatActivity;
import cm3.i;
import com.tencent.mm.ui.widget.dialog.o3;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f325885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f325886e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f325887f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f325888g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f325889h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, l lVar, AppCompatActivity appCompatActivity, String str, e eVar) {
        super(1);
        this.f325885d = iVar;
        this.f325886e = lVar;
        this.f325887f = appCompatActivity;
        this.f325888g = str;
        this.f325889h = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o3 dialog = (o3) obj;
        o.g(dialog, "dialog");
        if (this.f325885d.j()) {
            this.f325886e.invoke(new b(this.f325887f, this.f325888g, this.f325885d, dialog, this.f325889h));
        }
        return f0.f319900a;
    }
}
