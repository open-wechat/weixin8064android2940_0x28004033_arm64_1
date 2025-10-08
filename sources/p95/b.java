package p95;

import androidx.appcompat.app.AppCompatActivity;
import cm3.i;
import com.tencent.mm.ui.widget.dialog.o3;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import tl3.s;
import tl3.u;

/* loaded from: classes9.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f325880d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f325881e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f325882f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o3 f325883g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f325884h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity appCompatActivity, String str, i iVar, o3 o3Var, e eVar) {
        super(1);
        this.f325880d = appCompatActivity;
        this.f325881e = str;
        this.f325882f = iVar;
        this.f325883g = o3Var;
        this.f325884h = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        s.a(u.f365573f, this.f325880d, 1, this.f325881e, 9, false, this.f325882f, 16, null);
        this.f325883g.z();
        this.f325884h.f325899g = null;
        return f0.f319900a;
    }
}
