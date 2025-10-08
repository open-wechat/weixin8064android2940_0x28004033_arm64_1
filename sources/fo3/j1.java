package fo3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes13.dex */
public final class j1 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f232421d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f232422e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f232423f;

    /* renamed from: g, reason: collision with root package name */
    public final ProgressBar f232424g;

    /* renamed from: h, reason: collision with root package name */
    public final View f232425h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f232421d = (ViewGroup) itemView.findViewById(R.id.m_q);
        this.f232422e = (ImageView) itemView.findViewById(R.id.m_p);
        TextView textView = (TextView) itemView.findViewById(R.id.m_s);
        oj.o0(textView.getPaint(), 0.8f);
        this.f232423f = textView;
        this.f232424g = (ProgressBar) itemView.findViewById(R.id.m_r);
        this.f232425h = itemView.findViewById(R.id.a4f);
    }
}
