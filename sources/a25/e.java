package a25;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.autogen.events.ChattingUIPhotoInfoEvent;
import com.tencent.mm.storage.i8;
import dl.i2;

/* loaded from: classes3.dex */
public final class e implements j53.e, l43.o {

    /* renamed from: d, reason: collision with root package name */
    public final View f816d;

    /* renamed from: e, reason: collision with root package name */
    public final l43.n f817e;

    /* renamed from: f, reason: collision with root package name */
    public final k43.i f818f;

    /* renamed from: g, reason: collision with root package name */
    public l43.r f819g;

    /* renamed from: h, reason: collision with root package name */
    public float f820h;

    /* renamed from: i, reason: collision with root package name */
    public int f821i;

    /* renamed from: m, reason: collision with root package name */
    public int f822m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f823n;

    public e(View content, l43.n layer, k43.i iVar) {
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(layer, "layer");
        this.f816d = content;
        this.f817e = layer;
        this.f818f = iVar;
    }

    @Override // j53.e
    public void a(float f16, float f17) {
        int i16;
        int i17 = this.f822m;
        View view = this.f816d;
        if (i17 == 0 || this.f821i == 0) {
            this.f822m = view.getHeight();
            this.f821i = view.getWidth();
        }
        if (this.f821i == 0 || (i16 = this.f822m) == 0) {
            return;
        }
        float f18 = 1;
        float f19 = f18 - (f17 / i16);
        if (f19 > 1.0f) {
            f19 = 1.0f;
        }
        view.setPivotX(r0 / 2);
        view.setPivotY(this.f822m / 2);
        view.setScaleX(f19);
        view.setScaleY(f19);
        view.setTranslationX(f16);
        view.setTranslationY(f17);
        k43.i iVar = this.f818f;
        if (iVar != null) {
            iVar.Q1(f19);
        }
        this.f820h = f19;
        this.f817e.e(f18 - f19);
        if (this.f823n) {
            if (f16 == 0.0f) {
                if (f17 == 0.0f) {
                    this.f823n = false;
                }
            }
        }
        if (this.f823n) {
            return;
        }
        if (Math.abs(f16) > 10.0d || Math.abs(f17) > 10.0d) {
            this.f823n = true;
            f(1);
        }
    }

    @Override // j53.e
    public void b() {
        float f16 = this.f820h;
        View view = this.f816d;
        if (f16 < 1.0f) {
            k43.i iVar = this.f818f;
            if (iVar != null) {
                iVar.G1(view);
                return;
            }
            return;
        }
        f(2);
        view.setPivotX(this.f821i / 2);
        view.setPivotY(this.f822m / 2);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        this.f820h = 0.0f;
    }

    @Override // j53.e
    public boolean c(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return this.f817e.m(event);
    }

    @Override // j53.e
    public boolean d(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    public final void f(int i16) {
        i8 i8VarC;
        l43.r rVar = this.f819g;
        Object obj = rVar != null ? rVar.f295711a : null;
        z15.l lVar = obj instanceof z15.l ? (z15.l) obj : null;
        if (lVar == null || (i8VarC = lVar.c()) == null) {
            return;
        }
        ChattingUIPhotoInfoEvent chattingUIPhotoInfoEvent = new ChattingUIPhotoInfoEvent();
        i2 i2Var = chattingUIPhotoInfoEvent.f51390g;
        i2Var.f213120a = i8VarC;
        i2Var.f213121b = i16;
        chattingUIPhotoInfoEvent.e();
    }

    @Override // l43.o
    public void i() {
        b();
    }
}
