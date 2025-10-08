package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010%\u001a\u00020$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010(\u001a\u00020\u001e\u00a2\u0006\u0004\b)\u0010*J\u0016\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002R$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010#\u001a\u00020\u001e8\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\u00a8\u0006+"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusExpandMoreFriendsView;", "Landroid/widget/LinearLayout;", "", "", "userNameList", "Loh5/f0;", "setUserNameList", "Landroid/view/View;", "d", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "setRoot", "(Landroid/view/View;)V", "root", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "getTvTips", "()Landroid/widget/TextView;", "setTvTips", "(Landroid/widget/TextView;)V", "tvTips", "f", "Landroid/widget/LinearLayout;", "getAvatarLayout", "()Landroid/widget/LinearLayout;", "setAvatarLayout", "(Landroid/widget/LinearLayout;)V", "avatarLayout", "", "g", "I", "getAvatarCountLimit", "()I", "avatarCountLimit", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class TextStatusExpandMoreFriendsView extends LinearLayout {

    /* renamed from: d, reason: from kotlin metadata */
    public View root;

    /* renamed from: e, reason: from kotlin metadata */
    public TextView tvTips;

    /* renamed from: f, reason: from kotlin metadata */
    public LinearLayout avatarLayout;

    /* renamed from: g, reason: from kotlin metadata */
    public final int avatarCountLimit;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStatusExpandMoreFriendsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final int getAvatarCountLimit() {
        return this.avatarCountLimit;
    }

    public final LinearLayout getAvatarLayout() {
        return this.avatarLayout;
    }

    public final View getRoot() {
        return this.root;
    }

    public final TextView getTvTips() {
        return this.tvTips;
    }

    public final void setAvatarLayout(LinearLayout linearLayout) {
        this.avatarLayout = linearLayout;
    }

    public final void setRoot(View view) {
        this.root = view;
    }

    public final void setTvTips(TextView textView) {
        this.tvTips = textView;
    }

    public final void setUserNameList(List<String> list) {
        StringBuilder sb6 = new StringBuilder("setUserNameList: ");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusExpandMoreFriendsView", sb6.toString(), null);
        if (list == null || com.tencent.mm.sdk.platformtools.x8.L0(list)) {
            return;
        }
        TextView textView = this.tvTips;
        if (textView != null) {
            textView.setText(list.size() == 1 ? getContext().getResources().getString(R.string.ma7) : getContext().getResources().getString(R.string.ma6, Integer.valueOf(list.size())));
        }
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        LinearLayout linearLayout = this.avatarLayout;
        List<String> listI0 = ph5.n0.I0(list, this.avatarCountLimit);
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        Integer numValueOf = Integer.valueOf(R.dimen.cz);
        int dimensionPixelOffset = numValueOf != null ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(numValueOf.intValue()) : 0;
        Integer numValueOf2 = Integer.valueOf(R.dimen.bl);
        int dimensionPixelOffset2 = numValueOf2 != null ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(numValueOf2.intValue()) : 0;
        for (String str : listI0) {
            ImageView imageView = new ImageView(context);
            View view = new View(context);
            if (linearLayout != null) {
                linearLayout.addView(imageView);
            }
            if (linearLayout != null) {
                linearLayout.addView(view);
            }
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.width = dimensionPixelOffset;
            }
            if (layoutParams2 != null) {
                layoutParams2.height = dimensionPixelOffset;
            }
            imageView.setAdjustViewBounds(true);
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.width = dimensionPixelOffset2;
            }
            if (layoutParams4 != null) {
                layoutParams4.height = 1;
            }
            imageView.setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
            imageView.setImageResource(R.raw.default_avatar);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str);
        }
    }

    public /* synthetic */ TextStatusExpandMoreFriendsView(Context context, AttributeSet attributeSet, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStatusExpandMoreFriendsView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.avatarCountLimit = 3;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dol, this);
        this.root = viewInflate;
        if (viewInflate != null) {
            this.tvTips = (TextView) viewInflate.findViewById(R.id.oqc);
            this.avatarLayout = (LinearLayout) viewInflate.findViewById(R.id.hvl);
        }
    }
}
