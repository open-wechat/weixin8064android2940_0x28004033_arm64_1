package com.tencent.mm.plugin.vlog.ui.fake;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.model.f0;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.n;
import com.tencent.mm.plugin.vlog.model.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import com.tencent.mm.xeffect.effect.EffectManager;
import gk3.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.d0;
import ph5.n0;
import rb4.b;
import s63.d;
import tw4.a;
import wq4.c40;
import wq4.d40;
import wq4.t95;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/fake/VLogFakePlayActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class VLogFakePlayActivity extends MMActivity {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f165851h = 0;

    /* renamed from: e, reason: collision with root package name */
    public VideoCompositionPlayView f165852e;

    /* renamed from: f, reason: collision with root package name */
    public f f165853f;

    /* renamed from: g, reason: collision with root package name */
    public final EffectManager f165854g = new EffectManager();

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45580d41;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        float[] fArrN0;
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        d.f352260a = true;
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("composition_proto");
        c40 c40Var = new c40();
        if (byteArrayExtra != null) {
            try {
                c40Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        h1 h1VarD = x.d(c40Var, this.f165854g);
        f0.a(new n(), c40Var, false, new b(this), 2, null);
        Rect rect = new Rect();
        x.f(c40Var.f396131i.f397057g, rect);
        h1VarD.t(rect);
        xh3.n nVar = xh3.n.f423880a;
        LinkedList baseItemData = c40Var.f396133n.f395297e;
        o.f(baseItemData, "baseItemData");
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        ArrayList arrayListC = nVar.c(baseItemData, context);
        LinkedList values = c40Var.f396133n.f395296d.f410597d;
        o.f(values, "values");
        ArrayList arrayList = new ArrayList(d0.q(values, 10));
        Iterator it = values.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(((Integer) it.next()).intValue()));
        }
        float[] fArrN02 = n0.N0(arrayList);
        t95 t95Var = c40Var.f396133n.f395299g;
        if (t95Var != null) {
            LinkedList values2 = t95Var.f410597d;
            o.f(values2, "values");
            ArrayList arrayList2 = new ArrayList(d0.q(values2, 10));
            Iterator it5 = values2.iterator();
            while (it5.hasNext()) {
                arrayList2.add(Float.valueOf(((Integer) it5.next()).intValue()));
            }
            fArrN0 = n0.N0(arrayList2);
        } else {
            fArrN0 = null;
        }
        d40 d40Var = c40Var.f396131i;
        f fVar = new f(fArrN02, fArrN0, arrayListC, d40Var.f397055e, d40Var.f397056f);
        this.f165853f = fVar;
        h1VarD.p(fVar);
        f fVar2 = this.f165853f;
        if (fVar2 != null) {
            fVar2.e();
        }
        VideoCompositionPlayView videoCompositionPlayView = (VideoCompositionPlayView) findViewById(R.id.p4g);
        this.f165852e = videoCompositionPlayView;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) (videoCompositionPlayView != null ? videoCompositionPlayView.getLayoutParams() : null);
        if (layoutParams != null) {
            layoutParams.B = String.valueOf((rect.width() * 1.0f) / rect.height());
            VideoCompositionPlayView videoCompositionPlayView2 = this.f165852e;
            if (videoCompositionPlayView2 != null) {
                videoCompositionPlayView2.setLayoutParams(layoutParams);
            }
        }
        VideoCompositionPlayView videoCompositionPlayView3 = this.f165852e;
        if (videoCompositionPlayView3 != null) {
            videoCompositionPlayView3.l(h1VarD.e());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f fVar = this.f165853f;
        if (fVar != null) {
            fVar.a();
        }
        this.f165854g.k();
    }
}
