package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import g32.r6;
import gl.b8;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u0003\u00a2\u0006\u0004\b\n\u0010\rJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/view/MusicMvTabMyPostFragment;", "Lcom/tencent/mm/plugin/mv/ui/view/MusicMvTabFragment;", "Lcom/tencent/mm/modelbase/u0;", "", "getFeedFrom", "getType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MusicMvTabMyPostFragment extends MusicMvTabFragment {

    /* renamed from: w */
    public com.tencent.mm.protobuf.g f142918w;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicMvTabMyPostFragment(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment
    public void c(b8 b8Var, String str) {
        this.music = b8Var;
        this.keyword = str;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        al2 al2Var = new al2();
        al2Var.set(5, 93);
        al2Var.set(7, 93);
        rg0.j1.d().g(new r6(strE, 0L, this.f142918w, 0, al2Var, 0, 0L, false, null, 0L, null, null, null, false, false, null, false, null, 262016, null));
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment
    public int getFeedFrom() {
        return 4;
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment
    public int getType() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        if ((n1Var instanceof r6) && i16 == 0 && i17 == 0) {
            r6 r6Var = (r6) n1Var;
            this.f142918w = r6Var.Q();
            List<FinderObject> listW = r6Var.W();
            if (listW != null) {
                for (FinderObject finderObject : listW) {
                    if (finderObject != null) {
                        bb3.h1.f14026a.a(finderObject);
                        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                        boolean z16 = objectDesc == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null || finderMedia.getMediaType() != 2;
                        if (finderObject.getPrivateFlag() == 1) {
                            z16 = false;
                        }
                        if (z16) {
                            long id6 = finderObject.getId();
                            String objectNonceId = finderObject.getObjectNonceId();
                            if (!getFeedIdMap().contains(Long.valueOf(id6))) {
                                getDataList().add(new q3(new t3(id6, objectNonceId, finderObject, false, 8, null)));
                            }
                        }
                    }
                }
                getAdapter().notifyDataSetChanged();
                di5.a onSceneEndListener = getOnSceneEndListener();
                if (onSceneEndListener != null) {
                    onSceneEndListener.invoke();
                }
            }
            setHasMore(r6Var.f235687r);
        }
        getRlLayout().N(0);
        p3 resultListener = getResultListener();
        if (resultListener != null) {
            ((h0) resultListener).a(1, getAdapter().getItemCount());
        }
        WxRecyclerAdapter<q3> adapter = getAdapter();
        if (adapter != null && adapter.getItemCount() == 0) {
            LinearLayout emptyLL = getEmptyLL();
            if (emptyLL != null) {
                emptyLL.setVisibility(0);
            }
        } else {
            LinearLayout emptyLL2 = getEmptyLL();
            if (emptyLL2 != null) {
                emptyLL2.setVisibility(8);
            }
        }
        TextView loadingTv = getLoadingTv();
        if (loadingTv == null) {
            return;
        }
        loadingTv.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMvTabMyPostFragment(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        kotlin.jvm.internal.o.g(context, "context");
        rg0.j1.d().a(3736, this);
    }
}
