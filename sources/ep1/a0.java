package ep1;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.wallet_core.ui.WalletTextView;

/* loaded from: classes10.dex */
public class a0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f222639d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f222640e;

    /* renamed from: f, reason: collision with root package name */
    public final CdnImageView f222641f;

    /* renamed from: g, reason: collision with root package name */
    public final WalletTextView f222642g;

    public a0(View view) {
        super(view);
        this.f222639d = view;
        this.f222640e = (TextView) view.findViewById(R.id.c4r);
        this.f222641f = (CdnImageView) view.findViewById(R.id.c4q);
        this.f222642g = (WalletTextView) view.findViewById(R.id.c4s);
    }
}
