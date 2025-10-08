package com.tencent.mm.plugin.card.ui;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;

/* loaded from: classes.dex */
public abstract class CardDetailBaseUI extends MMActivity {

    /* renamed from: e */
    public View f89381e;

    /* renamed from: f */
    public ImageView f89382f;

    /* renamed from: g */
    public TextView f89383g;

    /* renamed from: h */
    public TextView f89384h;

    /* renamed from: i */
    public View f89385i;

    @Override // com.tencent.mm.ui.MMActivity
    public boolean noActionBar() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = ad.b(getContext()).inflate(R.layout.p9, (ViewGroup) null);
        this.f89381e = viewInflate;
        viewInflate.setBackgroundColor(getResources().getColor(R.color.bk));
        this.f89383g = (TextView) this.f89381e.findViewById(R.id.obn);
        this.f89384h = (TextView) this.f89381e.findViewById(R.id.nqs);
        this.f89382f = (ImageView) this.f89381e.findViewById(R.id.a4p);
        this.f89385i = this.f89381e.findViewById(R.id.d0v);
        if (getContentView() == null || ((ViewGroup) getContentView()).getChildCount() <= 0) {
            return;
        }
        View childAt = ((ViewGroup) getContentView()).getChildAt(0);
        ((ViewGroup) getContentView()).removeView(childAt);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        linearLayout.addView(this.f89381e, new LinearLayout.LayoutParams(-1, displayMetrics.widthPixels > displayMetrics.heightPixels ? getResources().getDimensionPixelSize(R.dimen.ax) : getResources().getDimensionPixelSize(R.dimen.ay)));
        linearLayout.addView(childAt);
        ((ViewGroup) getContentView()).addView(linearLayout);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        supportRequestWindowFeature(10);
        supportRequestWindowFeature(1);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setBackBtn(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f89382f.setOnClickListener(new m(this, onMenuItemClickListener));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMSubTitle(String str) {
        this.f89384h.setText(str);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMTitle(String str) {
        this.f89383g.setText(str);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMTitleColor(int i16) {
        this.f89383g.setTextColor(i16);
    }
}
