package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import java.util.List;
import wq4.af0;

/* loaded from: classes10.dex */
public class s0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final int f92884d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f92885e;

    /* renamed from: f, reason: collision with root package name */
    public List f92886f;

    /* renamed from: g, reason: collision with root package name */
    public final int f92887g;

    /* renamed from: h, reason: collision with root package name */
    public final int f92888h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout.LayoutParams f92889i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout.LayoutParams f92890m;

    /* renamed from: n, reason: collision with root package name */
    public q0 f92891n;

    public s0(Context context, int i16) throws Resources.NotFoundException {
        this.f92884d = 3;
        this.f92884d = i16;
        this.f92885e = context;
        int iB = is4.a.B(context);
        this.f92887g = context.getResources().getDimensionPixelSize(R.dimen.f37177vn);
        this.f92888h = (int) ((iB - (r3 * i16)) / (i16 + 1.0f));
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public af0 getItem(int i16) {
        List list;
        if (i16 >= 0) {
            List list2 = this.f92886f;
            if (i16 < (list2 == null ? 0 : list2.size()) && (list = this.f92886f) != null) {
                return (af0) list.get(i16);
            }
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f92886f == null) {
            return 0;
        }
        return (int) Math.ceil(r0.size() / this.f92884d);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [android.graphics.drawable.Drawable, android.view.View$OnClickListener, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v7, types: [android.graphics.drawable.Drawable, android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View, android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.View, android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.view.View, com.tencent.mm.plugin.emoji.ui.v2.PaddingImageView] */
    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        r0 r0Var;
        ?? r102;
        int i17 = this.f92884d;
        int i18 = this.f92887g;
        Object obj = null;
        if (view == null || view.getTag() == null) {
            Context context = this.f92885e;
            viewInflate = ad.b(context).inflate(R.layout.f44836a85, (ViewGroup) null);
            r0 r0Var2 = new r0(this);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.hhb);
            r0Var2.f92882a = linearLayout;
            int i19 = this.f92888h;
            linearLayout.setPadding(0, i19, 0, 0);
            viewInflate.setTag(r0Var2);
            for (int i26 = 0; i26 < i17; i26++) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                this.f92890m = layoutParams;
                layoutParams.leftMargin = i19;
                this.f92889i = new LinearLayout.LayoutParams(i18, i18);
                PaddingImageView paddingImageView = new PaddingImageView(context);
                LinearLayout.LayoutParams layoutParams2 = this.f92889i;
                paddingImageView.addView(paddingImageView.f92831d, layoutParams2);
                paddingImageView.addView(paddingImageView.f92832e, layoutParams2);
                r0Var2.f92882a.addView(paddingImageView, i26, this.f92890m);
            }
            r0Var = r0Var2;
        } else {
            r0Var = (r0) view.getTag();
            viewInflate = view;
        }
        int i27 = 0;
        while (i27 < i17) {
            int i28 = (i16 * i17) + i27;
            ?? r96 = (PaddingImageView) r0Var.f92882a.getChildAt(i27);
            List list = this.f92886f;
            if (i28 <= (list == null ? 0 : list.size()) - 1) {
                af0 item = getItem(i28);
                if (item != null) {
                    if (!x8.K0(item.f394715f)) {
                        vu0.a.b().h(item.f394715f, r96.getImageView(), cu1.f.a(item.f394715f, lq.s.f299225a.d(item.f394713d), i18, new Object[0]));
                        r96.setImportantForAccessibility(1);
                        r96.setContentDescription(a3.j(R.string.bvt));
                    } else if (x8.K0(item.f394714e)) {
                        r96.setImportantForAccessibility(4);
                        r102 = 0;
                        m2.s("MicroMsg.emoji.PreViewListGridAdapter", "this emoji has no thumb url and url. download faild", null);
                        r96.setClickable(true);
                        r96.getImageViewFG().setBackgroundResource(R.drawable.emoji_grid_item_seq_fg);
                        r96.setOnClickListener(new p0(this, r96, i28));
                    } else {
                        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).ga().h(item.f394714e, r96.getImageView(), cu1.f.a(item.f394714e, EmojiLogic.p(ru1.m.g(), "", item.f394713d), i18, new Object[0]));
                        r96.setImportantForAccessibility(1);
                        r96.setContentDescription(a3.j(R.string.bvt));
                    }
                    r102 = 0;
                    r96.setClickable(true);
                    r96.getImageViewFG().setBackgroundResource(R.drawable.emoji_grid_item_seq_fg);
                    r96.setOnClickListener(new p0(this, r96, i28));
                } else {
                    r102 = obj;
                    r96.getImageViewFG().setBackgroundDrawable(r102);
                    vu0.a.b().g("", r96.getImageView());
                    m2.s("MicroMsg.emoji.PreViewListGridAdapter", "item is null", r102);
                    r96.setClickable(false);
                    r96.setOnClickListener(r102);
                }
            } else {
                r102 = obj;
                r96.getImageViewFG().setBackgroundDrawable(r102);
                vu0.a.b().g("", r96.getImageView());
                r96.setClickable(false);
                r96.setOnClickListener(r102);
                r96.setImportantForAccessibility(4);
            }
            i27++;
            obj = r102;
        }
        return viewInflate;
    }
}
