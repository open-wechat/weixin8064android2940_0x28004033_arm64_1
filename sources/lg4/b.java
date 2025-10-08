package lg4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_payu.create.ui.WalletPayUOpenIntroView;

/* loaded from: classes10.dex */
public class b extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUOpenIntroView f298081d;

    public b(WalletPayUOpenIntroView walletPayUOpenIntroView, a aVar) {
        this.f298081d = walletPayUOpenIntroView;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        viewGroup.removeView((View) this.f298081d.f171213f.get(i16));
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        kg4.a[] aVarArr = this.f298081d.f171215h;
        if (aVarArr == null) {
            return 0;
        }
        return aVarArr.length;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i16) {
        WalletPayUOpenIntroView walletPayUOpenIntroView = this.f298081d;
        View view = (View) walletPayUOpenIntroView.f171213f.get(i16);
        viewGroup.addView(view);
        kg4.a aVar = walletPayUOpenIntroView.f171215h[i16];
        ImageView imageView = (ImageView) view.findViewById(R.id.iph);
        TextView textView = (TextView) view.findViewById(R.id.o_1);
        TextView textView2 = (TextView) view.findViewById(R.id.h0_);
        imageView.setImageResource(aVar.f289413a);
        textView.setText(aVar.f289414b);
        textView2.setText(aVar.f289415c);
        return view;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
