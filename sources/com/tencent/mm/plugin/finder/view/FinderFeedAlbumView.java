package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.rtmp.TXLiveConstants;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import wq4.q04;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bB#\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001c\u001a\u00020\b\u00a2\u0006\u0004\b\u001a\u0010\u001dJ\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016R\"\u0010\u000f\u001a\u00020\b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderFeedAlbumView;", "Lcom/tencent/mm/ui/widget/RoundedCornerFrameLayout;", "Lpp2/a6;", "Lpp2/y5;", "Lpp2/z5;", "adapter", "Loh5/f0;", "setAdapter", "", "m", "I", "getItemViewWidth", "()I", "setItemViewWidth", "(I)V", "itemViewWidth", "", "n", "F", "getPadding", "()F", "padding", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedAlbumView extends RoundedCornerFrameLayout implements pp2.a6 {

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f123282g;

    /* renamed from: h, reason: collision with root package name */
    public pp2.y5 f123283h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f123284i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int itemViewWidth;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final float padding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedAlbumView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123282g = new HashMap();
        this.itemViewWidth = -1;
        this.padding = getContext().getResources().getDimension(R.dimen.f36462bl) / 2;
    }

    public final pp2.z5 c(int i16, int i17, int i18, int i19, int i26) {
        on2.c cVar;
        pp2.y5 y5Var = this.f123283h;
        kotlin.jvm.internal.o.d(y5Var);
        on2.e eVar = (on2.e) y5Var;
        List list = eVar.f321098a;
        int integer = i26 == 0 ? ((q04) list.get(i26)).getInteger(2) : 2;
        LinkedList linkedList = (LinkedList) this.f123282g.get(Integer.valueOf(integer));
        pp2.z5 z5Var = linkedList != null ? (pp2.z5) linkedList.poll() : null;
        if (z5Var == null) {
            kotlin.jvm.internal.o.f(LayoutInflater.from(getContext()), "from(...)");
            Context context = getContext();
            int integer2 = i26 == 0 ? ((q04) list.get(i26)).getInteger(2) : 2;
            if (i26 == 0 && integer2 == 4 && eVar.f321099b) {
                View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.b2j, (ViewGroup) this, false);
                kotlin.jvm.internal.o.d(viewInflate);
                cVar = new on2.c(viewInflate);
            } else {
                ImageView imageView = new ImageView(context);
                imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                cVar = new on2.c(imageView);
            }
            z5Var = cVar;
        }
        z5Var.f329648a.setLayoutParams(new FrameLayout.LayoutParams(i16, i17));
        View view = z5Var.f329648a;
        view.setTag(R.id.e_6, z5Var);
        view.setTag(R.id.e_7, Integer.valueOf(integer));
        view.setTranslationX(i18);
        view.setTranslationY(i19);
        return z5Var;
    }

    public int getItemViewWidth() {
        return this.itemViewWidth;
    }

    public final float getPadding() {
        return this.padding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [com.tencent.mm.protobuf.e, wq4.q04] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.tencent.mm.plugin.finder.video.FinderVideoLayout] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // com.tencent.mm.ui.widget.RoundedCornerFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        pp2.z5 z5VarC;
        int i26;
        ?? r86;
        LinkedList linkedList;
        BaseFinderFeed baseFinderFeed;
        FinderItem feedObject;
        xm2.j7 j7VarB;
        super.onLayout(z16, i16, i17, i18, i19);
        int paddingTop = ((i19 - i17) - getPaddingTop()) - getPaddingBottom();
        int paddingStart = ((i18 - i16) - getPaddingStart()) - getPaddingEnd();
        pp2.y5 y5Var = this.f123283h;
        int size = y5Var != null ? ((on2.e) y5Var).f321098a.size() : 0;
        int i27 = 4;
        int i28 = 4 > size ? size : 4;
        if (i28 <= 0) {
            return;
        }
        boolean z17 = this.f123284i;
        if (z16 || z17) {
            removeAllViews();
            float f16 = paddingTop / 3.0f;
            float f17 = paddingStart / 3.0f;
            int i29 = 0;
            while (i29 < i28) {
                if (i29 != 0) {
                    float f18 = this.padding;
                    if (i29 == 1) {
                        z5VarC = c(fi5.d.b(f17), fi5.d.b(1.5f * f16), fi5.d.b((2 * f17) + f18), 0, i29);
                    } else if (i29 != 2) {
                        float f19 = 1.5f * f16;
                        z5VarC = c(fi5.d.b(f17), fi5.d.b(f19), fi5.d.b((2 * f17) + f18), fi5.d.b(f19 + f18), i29);
                    } else {
                        float f26 = 2;
                        z5VarC = c(fi5.d.b(f17 * f26), fi5.d.b(f16), 0, fi5.d.b((f26 * f16) + f18), i29);
                    }
                } else {
                    float f27 = 2;
                    z5VarC = c(fi5.d.b(f17 * f27), fi5.d.b(f27 * f16), 0, 0, i29);
                }
                View view = z5VarC.f329648a;
                addViewInLayout(view, i29, view.getLayoutParams());
                pp2.y5 y5Var2 = this.f123283h;
                if (y5Var2 != null) {
                    on2.e eVar = (on2.e) y5Var2;
                    View itemView = z5VarC.f329648a;
                    kotlin.jvm.internal.o.g(itemView, "itemView");
                    ?? r26 = (q04) eVar.f321098a.get(i29);
                    int integer = i29 == 0 ? ((q04) eVar.f321098a.get(i29)).getInteger(2) : 2;
                    if (i29 == 0 && integer == i27 && eVar.f321099b) {
                        View viewFindViewById = itemView.findViewById(R.id.e_k);
                        FinderVideoLayout finderVideoLayout = viewFindViewById instanceof FinderVideoLayout ? (FinderVideoLayout) viewFindViewById : 0;
                        kr krVarA = eVar.a();
                        if (krVarA == null || (linkedList = krVarA.f101354f) == null || (baseFinderFeed = (BaseFinderFeed) linkedList.getFirst()) == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (j7VarB = eVar.b()) == null) {
                            r86 = 1;
                            i26 = i29;
                        } else {
                            if (finderVideoLayout != 0) {
                                finderVideoLayout.setVideoCore(j7VarB);
                            }
                            if (finderVideoLayout != 0) {
                                FeedData feedDataB = FeedData.Companion.b(feedObject);
                                r86 = 1;
                                i26 = i29;
                                FinderVideoLayout.v(finderVideoLayout, i29, feedDataB, null, 0, false, null, null, false, false, null, TXLiveConstants.PUSH_EVT_ROOM_USERLIST, null);
                            } else {
                                r86 = 1;
                                i26 = i29;
                            }
                            if (finderVideoLayout != 0) {
                                finderVideoLayout.setMute(r86);
                            }
                            if (finderVideoLayout != 0) {
                                finderVideoLayout.setEnableShowLoading(false);
                            }
                        }
                    } else {
                        r86 = 1;
                        i26 = i29;
                        ImageView imageView = (ImageView) itemView;
                        String string = r26.getString(1);
                        if (string == null || string.length() == 0) {
                            imageView.setImageDrawable(new ColorDrawable(imageView.getContext().getResources().getColor(R.color.BW_93)));
                        } else {
                            oe2.p1 p1Var = oe2.p1.f319052a;
                            p1Var.e().b(new oe2.l1(r26, f40.f119622f, null, null, 12, null), p1Var.h(oe2.o1.f319025d)).c(imageView);
                        }
                    }
                    String string2 = r26.getString(r86);
                    if ((string2 == null || string2.length() == 0) ? r86 : false) {
                        itemView.setOnClickListener(null);
                    } else {
                        pp2.x5 x5Var = eVar.f321100c;
                        if (x5Var != null) {
                            itemView.setOnClickListener(new on2.d(x5Var, i26));
                        }
                    }
                } else {
                    i26 = i29;
                }
                i29 = i26 + 1;
                i27 = 4;
            }
            this.f123284i = false;
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        LinkedList linkedList;
        super.onViewRemoved(view);
        Object tag = view != null ? view.getTag(R.id.e_6) : null;
        pp2.z5 z5Var = tag instanceof pp2.z5 ? (pp2.z5) tag : null;
        Object tag2 = view != null ? view.getTag(R.id.e_7) : null;
        Integer num = tag2 instanceof Integer ? (Integer) tag2 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        if (z5Var != null) {
            Integer numValueOf = Integer.valueOf(iIntValue);
            HashMap map = this.f123282g;
            if (map.containsKey(numValueOf)) {
                Object obj = map.get(Integer.valueOf(iIntValue));
                kotlin.jvm.internal.o.d(obj);
                linkedList = (LinkedList) obj;
            } else {
                linkedList = new LinkedList();
                map.put(Integer.valueOf(iIntValue), linkedList);
            }
            if (linkedList.contains(z5Var)) {
                return;
            }
            linkedList.add(z5Var);
        }
    }

    @Override // pp2.a6
    public void setAdapter(pp2.y5 adapter) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f123283h = adapter;
        this.f123284i = true;
        isInLayout();
        post(new s8(this));
    }

    @Override // pp2.a6
    public void setItemViewWidth(int i16) {
        this.itemViewWidth = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedAlbumView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123282g = new HashMap();
        this.itemViewWidth = -1;
        this.padding = getContext().getResources().getDimension(R.dimen.f36462bl) / 2;
    }
}
