package od2;

import android.content.Context;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class z3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f318751d;

    /* renamed from: e */
    public final ArrayList f318752e;

    /* renamed from: f */
    public final int f318753f;

    /* renamed from: g */
    public final int f318754g;

    /* renamed from: h */
    public boolean f318755h;

    /* renamed from: i */
    public di5.l f318756i;

    /* renamed from: m */
    public boolean f318757m;

    public z3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f318751d = context;
        this.f318752e = new ArrayList();
        this.f318753f = 2;
        this.f318754g = 20;
        this.f318755h = true;
        for (int i16 = 0; i16 < 2; i16++) {
            this.f318752e.add("");
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318752e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        s3 holder = (s3) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.f318752e;
        CharSequence charSequence = (CharSequence) arrayList.get(i16);
        EditText editText = holder.f318531d;
        editText.setText(charSequence);
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        boolean z16 = ((CharSequence) obj).length() == 0;
        ImageView imageView = holder.f318532e;
        if (z16) {
            imageView.setVisibility(8);
        } else {
            this.f318755h = false;
            imageView.setVisibility(0);
        }
        imageView.setOnClickListener(new u3(holder));
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.setCursorVisible(true);
        editText.setFilters(new InputFilter[]{new x3(this), new y3(this.f318754g, com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2)});
        holder.f318533f.f318577e = i16;
        editText.setOnEditorActionListener(new v3(holder, editText));
        if (i16 == 0) {
            if (editText.getText().toString().length() == 0) {
                this.f318755h = true;
                editText.postDelayed(new w3(holder, editText), 300L);
            }
        }
        if (i16 == arrayList.size() - 1) {
            v();
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.aqr, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new s3(this, viewInflate);
    }

    public final void v() {
        Iterator it = this.f318752e.iterator();
        while (it.hasNext()) {
            if (!(((String) it.next()).length() == 0) || !this.f318755h) {
                di5.l lVar = this.f318756i;
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                    return;
                }
                return;
            }
        }
        di5.l lVar2 = this.f318756i;
        if (lVar2 != null) {
            lVar2.invoke(Boolean.FALSE);
        }
    }
}
