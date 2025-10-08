package kl4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.welab.ui.WelabAppInfoUI;
import dl4.q;
import java.util.List;

/* loaded from: classes9.dex */
public class f extends c2 {

    /* renamed from: d */
    public List f291331d;

    /* renamed from: e */
    public final /* synthetic */ WelabAppInfoUI f291332e;

    public f(WelabAppInfoUI welabAppInfoUI) {
        this.f291332e = welabAppInfoUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f291331d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        g gVar = (g) h3Var;
        gVar.f291333d.setTag(this.f291331d.get(i16));
        vu0.a.b().h((String) this.f291331d.get(i16), gVar.f291333d, q.f214902c.f214904b);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        WelabAppInfoUI welabAppInfoUI = this.f291332e;
        View viewInflate = welabAppInfoUI.getLayoutInflater().inflate(R.layout.d_8, viewGroup, false);
        g gVar = new g(welabAppInfoUI, viewInflate);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ha_);
        gVar.f291333d = imageView;
        imageView.setOnClickListener(welabAppInfoUI.f177903x);
        return gVar;
    }
}
