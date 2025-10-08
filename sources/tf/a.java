package tf;

import android.content.Context;
import com.tencent.maas.base.Rect2;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.handlebox.model.MJHandleBoxSettings;
import com.tencent.maas.instamovie.MJMovieSession;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    public final MJMovieSession f364170a;

    /* renamed from: b */
    public final Context f364171b;

    /* renamed from: c */
    public final Vec2 f364172c;

    /* renamed from: d */
    public final d f364173d;

    /* renamed from: e */
    public String f364174e;

    /* renamed from: f */
    public Rect2 f364175f;

    /* renamed from: g */
    public final g f364176g;

    /* renamed from: h */
    public final c f364177h;

    public a(MJMovieSession movieSession, Context context, Vec2 viewSize, vf.a handleBoxListener, d dVar) {
        o.g(movieSession, "movieSession");
        o.g(context, "context");
        o.g(viewSize, "viewSize");
        o.g(handleBoxListener, "handleBoxListener");
        this.f364170a = movieSession;
        this.f364171b = context;
        this.f364172c = viewSize;
        this.f364173d = dVar;
        new ArrayList();
        movieSession.setOnDidTapSegmentCallback(new MJMovieSession.OnDidTapSegment() { // from class: tf.a$$a
            @Override // com.tencent.maas.instamovie.MJMovieSession.OnDidTapSegment
            public final void onDidTapSegment(String str, long j16) {
                a this$0 = this.f364178a;
                o.g(this$0, "this$0");
                e.a("MJHandleBoxTouchHelper", "OnDidTapSegment segmentID: " + ((Object) str) + ", editOptions: " + j16);
                if (str != null) {
                    this$0.f364174e = str;
                    throw null;
                }
                this$0.f364170a.removeHandleBox();
                this$0.f364174e = null;
                throw null;
            }
        });
        movieSession.setOnWillShowHandleBoxCallback(new MJMovieSession.OnWillShowHandleBox() { // from class: tf.a$$b
            @Override // com.tencent.maas.instamovie.MJMovieSession.OnWillShowHandleBox
            public final void onWillShowHandleBox(String str, Vec2 vec2, Vec2 scale, float f16) {
                a this$0 = this.f364179a;
                o.g(this$0, "this$0");
                e.a("MJHandleBoxTouchHelper", "OnWillShowHandleBox segmentID: " + ((Object) str) + ", position: " + vec2 + ", scale: " + scale + ", rotation: " + f16);
                Rect2 rect2 = this$0.f364175f;
                if (rect2 == null) {
                    return;
                }
                uf.e eVar = (uf.e) ((n) this$0.f364176g).getValue();
                o.f(scale, "scale");
                eVar.getClass();
                e.a("MJHandleBoxGestureDetector", "setup rect origin: " + rect2.getOrigin() + ", size:" + rect2.getSize() + ", scale:" + scale + ", rotation:" + f16);
                eVar.f372604d = rect2;
                eVar.f372607g = scale.f29312x;
                eVar.f372606f = (float) Math.toDegrees((double) f16);
                float f17 = eVar.f372607g;
                eVar.f372603c.a(rect2, new Vec2(f17, f17), (float) Math.toRadians((double) eVar.f372606f));
            }
        });
        movieSession.setOnHandleBoxSettingsChangeCallback(new MJMovieSession.OnHandleBoxSettingsChanged() { // from class: tf.a$$c
            @Override // com.tencent.maas.instamovie.MJMovieSession.OnHandleBoxSettingsChanged
            public final void handleBoxSettingsChanged(MJHandleBoxSettings mJHandleBoxSettings) {
                d dVar2;
                a this$0 = this.f364180a;
                o.g(this$0, "this$0");
                e.a("MJHandleBoxTouchHelper", o.m("handleBoxSettingsChanged handleBoxSettings: ", mJHandleBoxSettings));
                if (mJHandleBoxSettings == null) {
                    return;
                }
                float f16 = mJHandleBoxSettings.getPosition().f29312x;
                Vec2 vec2 = this$0.f364172c;
                Vec2 vec22 = new Vec2(f16, vec2.f29313y - mJHandleBoxSettings.getPosition().f29313y);
                float f17 = 2;
                Rect2 rect2 = new Rect2(new Vec2(vec22.f29312x - (mJHandleBoxSettings.getContentSize().f29312x / f17), vec22.f29313y - (mJHandleBoxSettings.getContentSize().f29313y / f17)), mJHandleBoxSettings.getContentSize());
                e.a("MJHandleBoxTouchHelper", "origin:" + vec22 + ", viewSize: " + vec2 + ", contentSize: " + mJHandleBoxSettings.getContentSize() + ", segmentRect.origin:" + rect2.getOrigin() + ", segmentRect.size: " + rect2.getSize() + ", handleBoxSettings: " + mJHandleBoxSettings);
                this$0.f364175f = rect2;
                mJHandleBoxSettings.getScale();
                mJHandleBoxSettings.getRotation();
                this$0.getClass();
                Rect2 rect22 = this$0.f364175f;
                String str = this$0.f364174e;
                if (rect22 == null || str == null || (dVar2 = this$0.f364173d) == null) {
                    return;
                }
                Vec2 scale = mJHandleBoxSettings.getScale();
                o.f(scale, "scale");
                dVar2.a(rect22, scale, mJHandleBoxSettings.getRotation());
            }
        }, viewSize);
        movieSession.setOnDidRemoveSegmentCallback(new MJMovieSession.OnHandleBoxComplete() { // from class: tf.a$$d
            @Override // com.tencent.maas.instamovie.MJMovieSession.OnHandleBoxComplete
            public final void onHandleBoxComplete(String it) {
                a this$0 = this.f364181a;
                o.g(this$0, "this$0");
                o.f(it, "it");
                throw null;
            }
        });
        this.f364176g = h.a(new b(this));
        this.f364177h = new c(this);
    }
}
