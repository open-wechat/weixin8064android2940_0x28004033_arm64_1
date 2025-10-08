package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import gl.b8;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.xg4;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u0003\u00a2\u0006\u0004\b\n\u0010\rJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/view/MusicMvTabMachineFragment;", "Lcom/tencent/mm/plugin/mv/ui/view/MusicMvTabFragment;", "Lcom/tencent/mm/modelbase/u0;", "", "getFeedFrom", "getType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MusicMvTabMachineFragment extends MusicMvTabFragment {

    /* renamed from: w */
    public com.tencent.mm.protobuf.g f142915w;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicMvTabMachineFragment(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment
    public void c(b8 b8Var, String str) {
        String keyword = getKeyword();
        this.music = b8Var;
        this.keyword = keyword;
        com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvTabFragment", "syncBgFinderFeed " + str, null);
        if (b8Var != null) {
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            rg0.j1.d().g(new za3.k(context, this.f142915w));
        }
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment
    public int getFeedFrom() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment
    public int getType() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.MusicMvTabFragment, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        StringBuilder sb6 = new StringBuilder("onSceneEnd, type:");
        sb6.append(n1Var != null ? Integer.valueOf(n1Var.getType()) : null);
        sb6.append(", errType:");
        sb6.append(i16);
        sb6.append(", errcode:");
        sb6.append(i17);
        sb6.append(", errMsg:");
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvTabFragment", sb6.toString(), null);
        if (n1Var instanceof za3.k) {
            if (i16 == 0 && i17 == 0) {
                za3.k kVar = (za3.k) n1Var;
                xg4 xg4Var = kVar.f443154n;
                this.f142915w = xg4Var != null ? xg4Var.f414309e : null;
                if (xg4Var != null) {
                    LinkedList linkedList = xg4Var.f414308d;
                    linkedList.size();
                    Iterator it = linkedList.iterator();
                    while (true) {
                        boolean z16 = true;
                        if (!it.hasNext()) {
                            break;
                        }
                        FinderObject finderObject = (FinderObject) it.next();
                        if (finderObject != null) {
                            bb3.h1.f14026a.a(finderObject);
                            FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                            if (objectDesc != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.X(media)) != null && finderMedia.getMediaType() == 2) {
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
                    xg4 xg4Var2 = kVar.f443154n;
                    setHasMore(!(xg4Var2 != null && xg4Var2.f414310f == 0));
                    String str2 = xg4Var.f414319r;
                    di5.a onSceneEndListener = getOnSceneEndListener();
                    if (onSceneEndListener != null) {
                        onSceneEndListener.invoke();
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvTabFragment", "onSceneEnd GetFinderFavFeed " + getDataList().size() + ", hasMore:" + getHasMore() + ", report requestId:" + str2, null);
                    MvCreateActionStruct mvCreateActionStruct = xa3.g0.f421914b;
                    mvCreateActionStruct.C = mvCreateActionStruct.b("RequestId", str2, true);
                }
            }
            getRlLayout().N(0);
            p3 resultListener = getResultListener();
            if (resultListener != null) {
                ((h0) resultListener).a(0, getAdapter().getItemCount());
            }
            if (getAdapter().getItemCount() == 0) {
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
    public MusicMvTabMachineFragment(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        kotlin.jvm.internal.o.g(context, "context");
        rg0.j1.d().a(6860, this);
    }
}
