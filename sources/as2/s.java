package as2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyListUI;
import com.tencent.mm.ui.ad;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes3.dex */
public final class s extends c2 {

    /* renamed from: d */
    public final /* synthetic */ ForceNotifyListUI f8984d;

    public s(ForceNotifyListUI forceNotifyListUI) {
        this.f8984d = forceNotifyListUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f8984d.f129144m.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        Object obj = this.f8984d.f129144m.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        String field_UserName = ((yr2.j) obj).field_UserName;
        kotlin.jvm.internal.o.f(field_UserName, "field_UserName");
        return wk5.i0.l(field_UserName, "@app", false) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        TextView textView;
        x holder = (x) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ForceNotifyListUI forceNotifyListUI = this.f8984d;
        Object obj = forceNotifyListUI.f129144m.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        yr2.j jVar = (yr2.j) obj;
        int itemViewType = getItemViewType(i16);
        holder.f9002h = jVar.field_UserName;
        holder.f9003i = jVar.field_ForcePushId;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = holder.f9001g.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        boolean z16 = jVar.field_Status == 1;
        LinearLayout linearLayout = holder.f9000f;
        TextView textView2 = holder.f8998d;
        if (z16) {
            textView2.setVisibility(0);
            linearLayout.setVisibility(8);
            textView2.setText(forceNotifyListUI.getContext().getResources().getString(R.string.fey, new SimpleDateFormat("HH:mm").format(new Date(jVar.field_ExpiredTime))));
        } else {
            textView2.setVisibility(8);
            linearLayout.setVisibility(0);
        }
        if (itemViewType != 1 || (textView = holder.f8999e) == null) {
            return;
        }
        textView.setText(jVar.field_ExtInfo);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        ForceNotifyListUI forceNotifyListUI = this.f8984d;
        View viewInflate = ad.b(forceNotifyListUI.getContext()).inflate(R.layout.bbc, (ViewGroup) null);
        if (i16 == 0) {
            ((ViewStub) viewInflate.findViewById(R.id.kdo)).inflate();
        } else {
            ((ViewStub) viewInflate.findViewById(R.id.jkp)).inflate();
        }
        kotlin.jvm.internal.o.d(viewInflate);
        return new x(forceNotifyListUI, viewInflate);
    }
}
