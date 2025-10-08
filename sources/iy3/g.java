package iy3;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class g extends h3 {

    /* renamed from: d */
    public final /* synthetic */ i f275110d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, View view) {
        super(view);
        this.f275110d = iVar;
        ((TextView) view.findViewById(R.id.r5)).setOnClickListener(new f(this, iVar));
    }
}
