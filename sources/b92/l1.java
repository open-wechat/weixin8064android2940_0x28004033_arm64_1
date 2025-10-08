package b92;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import md2.k4;
import wq4.th1;

/* loaded from: classes14.dex */
public final class l1 extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(Context context, ViewGroup root) {
        super(context, root);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(root, "root");
    }

    @Override // b92.a
    public int a() {
        return R.layout.drh;
    }

    @Override // b92.a
    public void c(ae2.a0 singState) {
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(singState, "singState");
        View view = this.f13216b;
        ImageView imageView = (ImageView) view.findViewById(R.id.a_4);
        TextView textView = (TextView) view.findViewById(R.id.ndn);
        TextView textView2 = (TextView) view.findViewById(R.id.kb_);
        ae2.v vVar = singState instanceof ae2.v ? (ae2.v) singState : null;
        if (vVar != null) {
            Resources resources = this.f13215a.getResources();
            ae2.m mVar = vVar.f2687a;
            textView.setText(resources.getString(R.string.mjw, mVar.f2664e));
            th1 th1Var = mVar.f2661b;
            if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
                return;
            }
            textView2.setText(k4.G0(k4.f304092a, finderContact.getUsername(), finderContact.getNickname(), false, 4, null));
            kotlin.jvm.internal.o.d(imageView);
            b(imageView, finderContact);
        }
    }
}
