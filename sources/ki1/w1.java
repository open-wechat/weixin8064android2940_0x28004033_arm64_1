package ki1;

import com.tencent.mm.plugin.ball.view.FloatMenuView;

/* loaded from: classes13.dex */
public class w1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f289883d;

    /* renamed from: e */
    public final /* synthetic */ int f289884e;

    /* renamed from: f */
    public final /* synthetic */ boolean f289885f;

    /* renamed from: g */
    public final /* synthetic */ FloatMenuView f289886g;

    public w1(FloatMenuView floatMenuView, int i16, int i17, boolean z16) {
        this.f289886g = floatMenuView;
        this.f289883d = i16;
        this.f289884e = i17;
        this.f289885f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = FloatMenuView.I;
        FloatMenuView floatMenuView = this.f289886g;
        floatMenuView.j(this.f289883d, this.f289884e);
        wh1.b bVar = floatMenuView.f88169g;
        if (bVar != null) {
            bVar.f392010f = this.f289885f;
            bVar.x();
        }
    }
}
