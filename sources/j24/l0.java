package j24;

import android.os.SystemClock;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.kc;
import wq4.y16;

/* loaded from: classes4.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276357d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z14.f f276358e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(StoryGalleryView storyGalleryView, z14.f fVar) {
        super(0);
        this.f276357d = storyGalleryView;
        this.f276358e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        z14.h hVar = this.f276358e.f441069e;
        int i16 = StoryGalleryView.f162191l1;
        this.f276357d.getClass();
        if (!hVar.a()) {
            v14.v vVar = v14.w.f377876t;
            e24.j jVarR0 = vVar.i().R0(hVar.f441075a);
            if (jVarR0 != null) {
                jVarR0.field_localFlag &= -5;
                y16 y16VarE0 = jVarR0.E0();
                y16VarE0.f414840e = 0;
                y16VarE0.f414841f = kc.e();
                y16VarE0.f414843h = "";
                y16VarE0.f414844i = 3;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(vVar.e());
                sb6.append("");
                boolean z16 = x8.f182599a;
                sb6.append(SystemClock.elapsedRealtime());
                sb6.append(kc.c());
                byte[] bytes = sb6.toString().getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                y16VarE0.f414839d = rj.k.g(bytes);
                jVarR0.field_createTime = kc.e();
                byte[] byteArray = y16VarE0.toByteArray();
                kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
                jVarR0.field_postBuf = byteArray;
                vVar.i().v1((int) jVarR0.systemRowid, jVarR0);
            }
        }
        return oh5.f0.f319900a;
    }
}
