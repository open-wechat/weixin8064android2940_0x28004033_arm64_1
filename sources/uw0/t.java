package uw0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.msgsubscription.ui.SubscribeMsgDetailUI;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class t extends Preference {
    public final View.OnClickListener K;
    public final /* synthetic */ SubscribeMsgDetailUI L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(SubscribeMsgDetailUI subscribeMsgDetailUI, Context context, View.OnClickListener onClickListener) {
        super(context);
        this.L = subscribeMsgDetailUI;
        this.K = null;
        this.K = onClickListener;
        this.G = R.layout.cnh;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        TextView textView = (TextView) viewG.findViewById(R.id.o3b);
        textView.setOnClickListener(new s(this));
        SubscribeMsgDetailUI subscribeMsgDetailUI = this.L;
        if (subscribeMsgDetailUI.f67741h) {
            textView.setText(subscribeMsgDetailUI.getResources().getString(R.string.fo_));
            textView.setContentDescription(subscribeMsgDetailUI.getResources().getString(R.string.fo_) + "," + subscribeMsgDetailUI.getResources().getString(R.string.akc));
        } else {
            textView.setText(subscribeMsgDetailUI.getResources().getString(R.string.akj));
            textView.setContentDescription(subscribeMsgDetailUI.getResources().getString(R.string.akj) + "," + subscribeMsgDetailUI.getResources().getString(R.string.akc));
        }
        return viewG;
    }
}
