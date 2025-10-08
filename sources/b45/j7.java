package b45;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.transmit.ShareImageSelectorUI;

/* loaded from: classes9.dex */
public class j7 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final i7[] f12160d = {new i7(this, R.string.bmb, R.raw.share_to_friend_icon), new i7(this, R.string.bmc, R.raw.find_more_friend_photograph_icon), new i7(this, R.string.bma, R.raw.more_my_favorite)};

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShareImageSelectorUI f12161e;

    public j7(ShareImageSelectorUI shareImageSelectorUI) {
        this.f12161e = shareImageSelectorUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return 3;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f12160d[i16];
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        k7 k7Var;
        if (view == null || view.getTag() == null) {
            ShareImageSelectorUI shareImageSelectorUI = this.f12161e;
            View viewInflate = LayoutInflater.from(shareImageSelectorUI.getContext()).inflate(R.layout.f45469cn4, (ViewGroup) null);
            k7 k7Var2 = new k7(shareImageSelectorUI, viewInflate);
            view = viewInflate;
            k7Var = k7Var2;
        } else {
            k7Var = (k7) view.getTag();
        }
        i7 i7Var = this.f12160d[i16];
        if (i7Var != null) {
            k7Var.f12181b.setText(i7Var.f12142a);
            k7Var.f12180a.setImageResource(i7Var.f12143b);
        }
        return view;
    }
}
