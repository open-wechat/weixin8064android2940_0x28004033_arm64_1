package sc1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import h21.b5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import wt0.q0;

/* loaded from: classes4.dex */
public final class w extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f354734d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f354735e = new HashMap();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f354734d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        p holder = (p) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.f354734d;
        try {
            y yVar = (y) arrayList.get(i16);
            kotlin.jvm.internal.o.d(yVar);
            b5 b5Var = yVar.f354738a;
            ImageView imageView = holder.f354722d;
            if (imageView != null) {
                wt0.d0.f417016a.b(imageView, b5Var.field_brandIconURL, wt0.a.h(), q0.f417042d);
            }
            TextView textView = holder.f354723e;
            if (textView != null) {
                textView.setText(b5Var.field_nickname);
            }
            TextView textView2 = holder.f354724f;
            if (textView2 != null) {
                textView2.post(new v(holder, this, yVar));
            }
            View view = holder.f354725g;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 == null) {
                    return;
                }
                layoutParams2.setMarginStart(i16 != arrayList.size() + (-1) ? is4.a.f(view.getContext(), R.dimen.f36542dm) : 0);
                view.setLayoutParams(layoutParams2);
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrandPrivacyManagePage", "onBindViewHolder, get authScopeInfo fail since " + e16 + ", position: " + i16, null);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        return new p(parent);
    }

    public final void v(List fetchedUserAuthScopeList) {
        kotlin.jvm.internal.o.g(fetchedUserAuthScopeList, "fetchedUserAuthScopeList");
        ArrayList arrayList = this.f354734d;
        int size = arrayList.size();
        int size2 = fetchedUserAuthScopeList.size();
        m2.j("MicroMsg.AppBrandPrivacyManagePage", "appendFetchedUserAuthorizeScopeList, posInsert: " + size + ", insertCount: " + size2, null);
        arrayList.addAll(fetchedUserAuthScopeList);
        int i16 = 0;
        for (Object obj : fetchedUserAuthScopeList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            y yVar = (y) obj;
            HashMap map = this.f354735e;
            String field_username = yVar.f354738a.field_username;
            kotlin.jvm.internal.o.f(field_username, "field_username");
            map.put(field_username, new oh5.l(yVar, Integer.valueOf(i16 + size)));
            i16 = i17;
        }
        notifyItemRangeInserted(size, size2);
    }
}
