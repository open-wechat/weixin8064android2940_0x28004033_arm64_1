package sz1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f359802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f359803e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f359804f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f359805g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f359806h;

    public i(j jVar, String str, int i16, int i17, String str2) {
        this.f359806h = jVar;
        this.f359802d = str;
        this.f359803e = i16;
        this.f359804f = i17;
        this.f359805g = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f359802d;
        boolean zK0 = x8.K0(str);
        j jVar = this.f359806h;
        if (zK0) {
            jVar.f359807a.f94653w.setText(R.string.c69);
        } else {
            jVar.f359807a.f94653w.setText(str);
            jVar.f359807a.H = 2;
        }
        if (this.f359803e == 1) {
            jVar.f359807a.f94651u.setText(R.string.c7u);
            jVar.f359807a.f94651u.setOnClickListener(new g(this));
        } else {
            jVar.f359807a.f94651u.setText(R.string.c7t);
            jVar.f359807a.f94651u.setOnClickListener(new h(this));
        }
        jVar.f359807a.f94649s.clearAnimation();
        FaceActionUI faceActionUI = jVar.f359807a;
        faceActionUI.f94638e.setVisibility(8);
        faceActionUI.f94641h.setVisibility(0);
        faceActionUI.f94649s.clearAnimation();
        faceActionUI.f94645o.setVisibility(0);
        faceActionUI.f94639f.setVisibility(8);
        rz1.u.B.f351129y = 3;
        jVar.f359807a.f94637J = 3;
    }
}
