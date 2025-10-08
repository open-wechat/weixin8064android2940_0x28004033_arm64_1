package ja4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class d extends c2 {

    /* renamed from: d */
    public final List f279004d = new ArrayList();

    /* renamed from: e */
    public int f279005e = -1;

    /* renamed from: f */
    public ImageView f279006f = null;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f279004d).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        c cVar = (c) h3Var;
        ArrayList arrayList = (ArrayList) this.f279004d;
        String str = ((b) arrayList.get(i16)).f279000a;
        int i17 = ((b) arrayList.get(i16)).f279001b;
        cVar.f279002d.setText(str);
        int i18 = this.f279005e;
        ImageView imageView = cVar.f279003e;
        if (i18 == i17) {
            imageView.setVisibility(0);
            this.f279006f = imageView;
        } else {
            imageView.setVisibility(8);
        }
        cVar.itemView.setOnClickListener(new a(this, cVar, i17));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new c(this, View.inflate(viewGroup.getContext(), R.layout.c7v, null));
    }
}
