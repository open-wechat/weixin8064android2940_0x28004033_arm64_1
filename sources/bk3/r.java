package bk3;

import android.content.res.AssetManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.MusicLrcView;
import com.tencent.mm.plugin.recordvideo.ui.editor.view.BehaviorStatusView;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxTingSwitch;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.hk;
import com.tencent.mm.view.MMPAGView;
import hj3.w1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v55.c1;

/* loaded from: classes12.dex */
public class r extends d {

    /* renamed from: i */
    public final oh5.g f16854i;

    /* renamed from: m */
    public final oh5.g f16855m;

    public r(di5.p pVar) {
        super(pVar, null, false);
        this.f16854i = oh5.h.a(p.f16852d);
        this.f16855m = oh5.h.a(q.f16853d);
    }

    public static void w(r rVar, MusicLrcView musicLrcView, g gVar, int i16, di5.l lVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkScrollText");
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        if ((i17 & 8) != 0) {
            lVar = null;
        }
        rVar.getClass();
        boolean zB = kotlin.jvm.internal.o.b(gVar.f16838e, x.f16861a);
        musicLrcView.setDefaultXPaused(i16);
        if (zB) {
            musicLrcView.post(new n(musicLrcView, lVar, i16, rVar));
            return;
        }
        musicLrcView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        musicLrcView.setMarqueeRepeatLimit(-1);
        musicLrcView.d(false, -1);
    }

    @Override // bk3.d, c75.r
    public int e() {
        return R.layout.dhl;
    }

    @Override // bk3.d, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        holder.itemView.setBackground(hk.f195727a.b(((Number) ((oh5.n) this.f16854i).getValue()).intValue(), ((Number) ((oh5.n) this.f16855m).getValue()).intValue(), 0.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override // bk3.d, c75.r
    /* renamed from: o */
    public void h(s0 holder, g item, int i16, int i17, boolean z16, List list) {
        String str;
        String str2;
        jk3.i iVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.q05);
        MusicLrcView musicLrcView = (MusicLrcView) holder.itemView.findViewById(R.id.qg9);
        View viewFindViewById = holder.itemView.findViewById(R.id.jyc);
        MMPAGView mMPAGView = (MMPAGView) holder.itemView.findViewById(R.id.k01);
        mMPAGView.o(c1.f378898a.g(new RepairerConfigRfxTingSwitch()) == 1);
        MusicLrcView musicLrcView2 = (MusicLrcView) holder.itemView.findViewById(R.id.k04);
        View viewFindViewById2 = holder.itemView.findViewById(R.id.qg5);
        AssetManager assets = mMPAGView.getContext().getAssets();
        kotlin.jvm.internal.o.f(assets, "getAssets(...)");
        mMPAGView.k(assets, "ting_music_play_icon.pag");
        mMPAGView.setRepeatCount(-1);
        AudioCacheInfo audioCacheInfo = item.f16837d;
        int i18 = audioCacheInfo.f146496e;
        kotlin.jvm.internal.o.d(viewFindViewById);
        t(i18, viewFindViewById, mMPAGView, item.f16838e);
        m mVar = item instanceof m ? (m) item : null;
        if (mVar != null && (iVar = mVar.f16845i) != null) {
            if (iVar instanceof jk3.f) {
                if (viewFindViewById2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/model/MusicPickerV2RecommendItemConvert", "setBehaviorStatusView", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/model/MusicPickerDataListItem;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/recordvideo/ui/editor/music/model/MusicPickerV2RecommendItemConvert", "setBehaviorStatusView", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/model/MusicPickerDataListItem;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/model/MusicPickerV2RecommendItemConvert", "setBehaviorStatusView", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/model/MusicPickerDataListItem;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/recordvideo/ui/editor/music/model/MusicPickerV2RecommendItemConvert", "setBehaviorStatusView", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/model/MusicPickerDataListItem;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            BehaviorStatusView behaviorStatusView = viewFindViewById2 != null ? (BehaviorStatusView) viewFindViewById2.findViewById(R.id.qg4) : null;
            if (behaviorStatusView != null) {
                behaviorStatusView.a(iVar);
            }
        }
        String str3 = audioCacheInfo.f146510v;
        kotlin.jvm.internal.o.d(imageView);
        s(str3, imageView);
        kotlin.jvm.internal.o.d(musicLrcView);
        ArrayList arrayList3 = audioCacheInfo.f146498g;
        if (arrayList3 == null || arrayList3.isEmpty()) {
            if (audioCacheInfo.f146499h.isEmpty()) {
                str2 = audioCacheInfo.f146508t;
            } else {
                str2 = audioCacheInfo.f146508t + " - " + x8.c1(audioCacheInfo.f146499h, ",");
            }
            musicLrcView.setText(str2);
        } else {
            ArrayList arrayList4 = audioCacheInfo.f146498g;
            w1 w1Var = MusicLrcView.f146811o;
            musicLrcView.b(arrayList4, null);
        }
        w(this, musicLrcView, item, 0, null, 12, null);
        kotlin.jvm.internal.o.d(musicLrcView2);
        if (audioCacheInfo.f146499h.isEmpty()) {
            str = audioCacheInfo.f146508t;
        } else {
            str = audioCacheInfo.f146508t + " - " + x8.c1(audioCacheInfo.f146499h, ",");
        }
        u(musicLrcView2, str);
        v(musicLrcView2, audioCacheInfo.B);
        w(this, musicLrcView2, item, 0, new o(musicLrcView, musicLrcView2), 4, null);
        d.n(this, viewFindViewById, item.f16838e, null, 4, null);
        di5.p pVar = this.f16828e;
        if (pVar != null) {
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            pVar.invoke(itemView, item);
        }
    }
}
