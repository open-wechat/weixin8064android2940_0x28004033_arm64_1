package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import gl.b8;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.m01;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u0003\u00a2\u0006\u0004\b\n\u0010\rJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/view/MusicMvTabMyFavFragment;", "Lcom/tencent/mm/plugin/mv/ui/view/MusicMvTabFragment;", "Lcom/tencent/mm/modelbase/u0;", "", "getFeedFrom", "getType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MusicMvTabMyFavFragment extends MusicMvTabFragment {

    /* renamed from: w */
    public com.tencent.mm.protobuf.g f142916w;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicMvTabMyFavFragment(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment
    public void c(b8 b8Var, String str) {
        this.music = b8Var;
        this.keyword = str;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rg0.j1.d().g(new za3.l(np2.c.e(context), this.f142916w));
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment
    public int getFeedFrom() {
        return 5;
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment
    public int getType() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        if (n1Var instanceof za3.l) {
            int i18 = 2;
            boolean z16 = true;
            if (i16 == 0 && i17 == 0) {
                za3.l lVar = (za3.l) n1Var;
                m01 m01Var = lVar.f443157n;
                this.f142916w = m01Var != null ? m01Var.getByteString(2) : null;
                m01 m01Var2 = lVar.f443157n;
                if (m01Var2 != null) {
                    m01Var2.getInteger(4);
                    Iterator it = m01Var2.getList(1).iterator();
                    while (it.hasNext()) {
                        FinderObject finderObject = (FinderObject) it.next();
                        if (finderObject != null) {
                            bb3.h1.f14026a.a(finderObject);
                            FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                            if ((objectDesc == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null || finderMedia.getMediaType() != i18) ? z16 : false) {
                                long id6 = finderObject.getId();
                                String objectNonceId = finderObject.getObjectNonceId();
                                if (!getFeedIdMap().contains(Long.valueOf(id6))) {
                                    getDataList().add(new q3(new t3(id6, objectNonceId, finderObject, false, 8, null)));
                                }
                            }
                            i18 = 2;
                            z16 = true;
                        }
                    }
                    getAdapter().notifyDataSetChanged();
                    m01 m01Var3 = lVar.f443157n;
                    Integer numValueOf = m01Var3 != null ? Integer.valueOf(m01Var3.getInteger(3)) : null;
                    setHasMore(numValueOf == null || numValueOf.intValue() != 0);
                    di5.a onSceneEndListener = getOnSceneEndListener();
                    if (onSceneEndListener != null) {
                        onSceneEndListener.invoke();
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvTabFragment", "onSceneEnd GetFinderFavFeed " + getDataList().size() + ", hasMore:" + getHasMore(), null);
                }
            }
            getRlLayout().N(0);
            p3 resultListener = getResultListener();
            if (resultListener != null) {
                ((h0) resultListener).a(2, getAdapter().getItemCount());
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
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMvTabMyFavFragment(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        kotlin.jvm.internal.o.g(context, "context");
        rg0.j1.d().a(3966, this);
    }
}
