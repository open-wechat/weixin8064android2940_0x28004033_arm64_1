package g24;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.story.ui.view.CommentAvatarImageView;
import com.tencent.mm.plugin.story.ui.view.CommentItemView;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.Collections;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public abstract class l extends h3 {

    /* renamed from: d */
    public final CommentAvatarImageView f235264d;

    /* renamed from: e */
    public final TextView f235265e;

    /* renamed from: f */
    public final TextView f235266f;

    /* renamed from: g */
    public final View f235267g;

    /* renamed from: h */
    public final View f235268h;

    /* renamed from: i */
    public final /* synthetic */ q f235269i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q qVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f235269i = qVar;
        View viewFindViewById = itemView.findViewById(R.id.nkz);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f235264d = (CommentAvatarImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.nl8);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f235265e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.nl2);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f235266f = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.nl0);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f235267g = viewFindViewById4;
        this.f235268h = h();
    }

    public abstract View h();

    public void i(int i16, x14.a comment) {
        kotlin.jvm.internal.o.g(comment, "comment");
        View view = this.itemView;
        if (view instanceof CommentItemView) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.story.ui.view.CommentItemView");
            ((CommentItemView) view).setComment(comment);
        }
        View view2 = this.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/adapter/StoryCommentAdapter$BaseStoryCommentViewHolder", "onBind", "(ILcom/tencent/mm/plugin/story/model/comment/StoryCommentItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/story/ui/adapter/StoryCommentAdapter$BaseStoryCommentViewHolder", "onBind", "(ILcom/tencent/mm/plugin/story/model/comment/StoryCommentItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.itemView.post(new i(this));
        this.f235267g.setOnClickListener(new j(this.f235269i));
        if (this.itemView instanceof CommentItemView) {
            boolean z16 = comment.f419402f;
            View view3 = this.f235268h;
            if (z16) {
                view3.getBackground().setColorFilter(new PorterDuffColorFilter(this.itemView.getContext().getResources().getColor(R.color.a3), PorterDuff.Mode.SRC_ATOP));
            } else {
                view3.getBackground().setColorFilter(new PorterDuffColorFilter(this.itemView.getContext().getResources().getColor(R.color.a7g), PorterDuff.Mode.SRC_ATOP));
            }
        }
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        String str = comment.f419397a;
        d3 d3VarN = o3VarFa.n(str, true);
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        TextView textView = this.f235265e;
        Context context = textView.getContext();
        String strL2 = d3VarN != null ? d3VarN.l2() : null;
        if (strL2 == null) {
            strL2 = "";
        }
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        CharSequence charSequenceJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, strL2, textSize);
        d3 d3VarN2 = ((u1) ((i3) j1.s(i3.class))).fa().n(comment.f419406j, true);
        x90.x xVar2 = (x90.x) n0.c(x90.x.class);
        Context context2 = textView.getContext();
        String strL22 = d3VarN2 != null ? d3VarN2.l2() : null;
        String str2 = strL22 != null ? strL22 : "";
        float textSize2 = textView.getTextSize();
        ((w90.e) xVar2).getClass();
        SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str2, textSize2);
        if (comment.f419408l != 0) {
            charSequenceJ = ((Object) charSequenceJ) + ' ' + textView.getContext().getResources().getString(R.string.y0) + ' ' + ((Object) spannableStringJ);
        }
        textView.setText(charSequenceJ);
        x90.x xVar3 = (x90.x) n0.c(x90.x.class);
        TextView textView2 = this.f235266f;
        Context context3 = textView2.getContext();
        float textSize3 = textView2.getTextSize();
        ((w90.e) xVar3).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context3, comment.f419398b, textSize3));
        com.tencent.mm.feature.avatar.w wVar = (com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class));
        CommentAvatarImageView commentAvatarImageView = this.f235264d;
        wVar.ga(commentAvatarImageView, str);
        v14.w.f377876t.g().d1(str).y0();
        commentAvatarImageView.getClass();
        if (!TextUtils.equals(commentAvatarImageView.f161992d, str)) {
            commentAvatarImageView.f161992d = str;
        }
        commentAvatarImageView.setHintBg(comment.f419403g ? commentAvatarImageView.getResources().getColor(R.color.a7g) : 0);
        commentAvatarImageView.setOnClickListener(new k(comment, this));
    }
}
