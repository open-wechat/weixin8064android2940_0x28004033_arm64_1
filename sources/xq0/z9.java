package xq0;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class z9 extends x9 {

    /* renamed from: i, reason: collision with root package name */
    public di5.a f426873i;

    @Override // xq0.x9
    public boolean A(int i16) {
        if (i16 == 0) {
            return false;
        }
        int i17 = i16 - 1;
        ArrayList arrayList = this.f426836f;
        if (i17 >= 0 && i17 < arrayList.size()) {
            hi3.o oVar = (hi3.o) ph5.n0.Y(arrayList, i17);
            if (oVar != null) {
                return oVar.f261968m;
            }
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingTemplateAdapterWithoutEmptyTemplate", "getTemplateIsAIGC - invalid position: " + i16, null);
        return false;
    }

    @Override // xq0.x9
    public boolean C(int i16) {
        if (i16 == 0) {
            return false;
        }
        int i17 = i16 - 1;
        ArrayList arrayList = this.f426836f;
        if (i17 >= 0 && i17 < arrayList.size()) {
            hi3.o oVar = (hi3.o) ph5.n0.Y(arrayList, i17);
            if (oVar != null) {
                return oVar.f261964i;
            }
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingTemplateAdapterWithoutEmptyTemplate", "getTemplateIsFavorite - invalid position: " + i16, null);
        return false;
    }

    @Override // xq0.x9
    public com.tencent.mm.protobuf.g F(int i16) {
        if (i16 == 0) {
            return null;
        }
        int i17 = i16 - 1;
        ArrayList arrayList = this.f426836f;
        boolean z16 = false;
        if (i17 >= 0 && i17 < arrayList.size()) {
            z16 = true;
        }
        if (z16) {
            hi3.o oVar = (hi3.o) ph5.n0.Y(arrayList, i17);
            if (oVar != null) {
                return oVar.f261963h;
            }
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingTemplateAdapterWithoutEmptyTemplate", "invalid position: " + i16, null);
        return null;
    }

    @Override // xq0.x9
    public void H(String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        super.H(templateId);
        if (kotlin.jvm.internal.o.b(templateId, "kEmptyTemplateId")) {
            notifyItemChanged(0, v9.f426782d);
        }
    }

    @Override // xq0.x9
    public void J(String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        super.J(templateId);
        if (kotlin.jvm.internal.o.b(templateId, "kEmptyTemplateId")) {
            notifyItemChanged(0, v9.f426782d);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f426836f.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        hi3.l lVar;
        int i17 = i16 - 1;
        if (i16 == 0) {
            hi3.l lVar2 = hi3.l.f261949e;
            return 1;
        }
        hi3.o oVar = (hi3.o) ph5.n0.Y(this.f426836f, i17);
        if (oVar != null && (lVar = oVar.f261956a) != null) {
            return lVar.f261952d;
        }
        hi3.l lVar3 = hi3.l.f261949e;
        return 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        fa holder = (fa) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (i16 != 0) {
            v(i16 - 1, holder);
            return;
        }
        holder.f426361d = "kEmptyTemplateId";
        String strR = is4.a.r(holder.itemView.getContext(), R.string.lfx);
        TextView textView = holder.f426363f;
        textView.setText(strR);
        textView.setVisibility(8);
        MMRoundCornerImageView mMRoundCornerImageView = holder.f426362e;
        mMRoundCornerImageView.setImageResource(R.drawable.f37852cl3);
        mMRoundCornerImageView.setBackgroundColor(0);
        View view = holder.f426365h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingTemplateAdapterWithEmptyTemplate", "bindEmptyTemplate", "(Lcom/tencent/mm/mj_publisher/finder/shoot_composing/TemplateNormalViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingTemplateAdapterWithEmptyTemplate", "bindEmptyTemplate", "(Lcom/tencent/mm/mj_publisher/finder/shoot_composing/TemplateNormalViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        holder.f426364g.setVisibility(8);
        holder.itemView.setOnClickListener(new y9(this));
    }

    @Override // xq0.x9
    public int w(int i16) {
        return i16 - 1;
    }

    @Override // xq0.x9
    public int x(int i16) {
        return i16 + 1;
    }

    @Override // xq0.x9
    public String y(int i16) {
        if (i16 == 0) {
            return "kEmptyTemplateId";
        }
        int i17 = i16 - 1;
        ArrayList arrayList = this.f426836f;
        boolean z16 = false;
        if (i17 >= 0 && i17 < arrayList.size()) {
            z16 = true;
        }
        if (z16) {
            hi3.o oVar = (hi3.o) ph5.n0.Y(arrayList, i17);
            if (oVar != null) {
                return oVar.f261957b;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingTemplateAdapterWithoutEmptyTemplate", "invalid position: " + i16, null);
        }
        return null;
    }
}
