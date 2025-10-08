package i24;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.CommentItemView;
import com.tencent.mm.plugin.story.ui.view.CommentsContainer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import r53.i3;

/* loaded from: classes4.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CommentsContainer f266432d;

    public k(CommentsContainer commentsContainer) {
        this.f266432d = commentsContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = CommentsContainer.f162004r;
        StringBuilder sb6 = new StringBuilder("LogStory: animNext ");
        CommentsContainer commentsContainer = this.f266432d;
        sb6.append(commentsContainer.f162007f);
        sb6.append(' ');
        sb6.append(commentsContainer.isPause);
        sb6.append(' ');
        ArrayList arrayList = commentsContainer.f162006e;
        sb6.append(arrayList.size());
        String string = sb6.toString();
        String str = commentsContainer.f162005d;
        m2.j(str, string, null);
        if (commentsContainer.isPause || arrayList.size() <= 0) {
            return;
        }
        int i17 = commentsContainer.f162007f + 1;
        commentsContainer.f162007f = i17;
        int size = i17 % arrayList.size();
        commentsContainer.f162007f = size;
        Object obj = arrayList.get(size);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        x14.a aVar = (x14.a) obj;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(commentsContainer.getContext());
        boolean z16 = aVar.f419403g;
        View viewInflate = layoutInflaterFrom.inflate(z16 ? R.layout.cwb : R.layout.cwa, (ViewGroup) commentsContainer, false);
        viewInflate.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        View viewFindViewById = viewInflate.findViewById(R.id.nkz);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.nl8);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.nl2);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        imageView.setClickable(false);
        com.tencent.mm.feature.avatar.w wVar = (com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class));
        String str2 = aVar.f419397a;
        wVar.ga(imageView, str2);
        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(str2, true);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = textView.getContext();
        String strL2 = d3VarN != null ? d3VarN.l2() : null;
        if (strL2 == null) {
            strL2 = "";
        }
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        CharSequence charSequenceJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, strL2, textSize);
        d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(aVar.f419406j, true);
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = textView.getContext();
        String strL22 = d3VarN2 != null ? d3VarN2.l2() : null;
        if (strL22 == null) {
            strL22 = "";
        }
        float textSize2 = textView.getTextSize();
        ((w90.e) xVar2).getClass();
        SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context2, strL22, textSize2);
        if (aVar.f419408l != 0) {
            charSequenceJ = ((Object) charSequenceJ) + ' ' + textView.getContext().getResources().getString(R.string.y0) + ' ' + ((Object) spannableStringJ);
        }
        textView.setText(charSequenceJ);
        if (z16) {
            textView2.setVisibility(8);
            ah0.v.c(textView);
        } else {
            x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
            Context context3 = textView2.getContext();
            float textSize3 = textView2.getTextSize();
            ((w90.e) xVar3).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context3, aVar.f419398b, textSize3));
        }
        viewInflate.setOnClickListener(new j(commentsContainer));
        CommentItemView commentItemView = (CommentItemView) viewInflate;
        int measuredHeight = (commentsContainer.getMeasuredHeight() * 2) / 3;
        m2.j(str, "LogStory: is enhance comment " + aVar.f419405i, null);
        commentItemView.setId(size);
        commentItemView.setVisibility(4);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = commentsContainer.getMeasuredHeight() - measuredHeight;
        commentsContainer.addView(commentItemView, layoutParams);
        commentsContainer.post(new i(commentItemView, commentsContainer, aVar, measuredHeight));
    }
}
