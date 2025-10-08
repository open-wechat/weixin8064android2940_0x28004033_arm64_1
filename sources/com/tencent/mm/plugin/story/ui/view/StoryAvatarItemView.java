package com.tencent.mm.plugin.story.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.storage.d3;
import gl.d4;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import r53.i3;
import rg0.j1;
import rt.z;
import w90.e;
import x90.x;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB!\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u00a2\u0006\u0004\b\r\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/StoryAvatarItemView;", "Landroid/widget/RelativeLayout;", "", d4.COL_USERNAME, "Loh5/f0;", "setAvatar", "", "count", "setTipCount", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "style", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class StoryAvatarItemView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final int f162036d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f162037e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f162038f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f162039g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryAvatarItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        o.g(attributeSet, "attributeSet");
        this.f162036d = a.b(getContext(), 2);
        View.inflate(getContext(), R.layout.cw7, this);
        View viewFindViewById = findViewById(R.id.f43327nk3);
        o.f(viewFindViewById, "findViewById(...)");
        this.f162037e = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f43328nk4);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f162038f = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f43329nk5);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f162039g = (TextView) viewFindViewById3;
    }

    public final void setAvatar(String username) {
        o.g(username, "username");
        w wVar = (w) ((z) n0.c(z.class));
        ImageView imageView = this.f162037e;
        wVar.ma(imageView, username, 0.5f);
        imageView.setBackground(getResources().getDrawable(R.drawable.b3u));
        int i16 = this.f162036d;
        imageView.setPadding(i16, i16, i16, i16);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(username, true);
        x xVar = (x) n0.c(x.class);
        Context context = getContext();
        String strL2 = d3VarN != null ? d3VarN.l2() : null;
        if (strL2 == null) {
            strL2 = "";
        }
        TextView textView = this.f162038f;
        float textSize = textView.getTextSize();
        ((e) xVar).getClass();
        textView.setText(a0.j(context, strL2, textSize));
    }

    public final void setTipCount(int i16) {
        TextView textView = this.f162039g;
        if (i16 <= 0) {
            textView.setVisibility(8);
        } else {
            textView.setText(String.valueOf(i16));
            textView.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryAvatarItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        o.g(attributeSet, "attributeSet");
        this.f162036d = a.b(getContext(), 2);
        View.inflate(getContext(), R.layout.cw7, this);
        View viewFindViewById = findViewById(R.id.f43327nk3);
        o.f(viewFindViewById, "findViewById(...)");
        this.f162037e = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f43328nk4);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f162038f = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f43329nk5);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f162039g = (TextView) viewFindViewById3;
    }
}
