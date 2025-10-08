package ge3;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.patmsg.ui.AvatarPatTipImageView;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int[] f237776d;

    /* renamed from: e */
    public final /* synthetic */ AvatarPatTipImageView f237777e;

    public a(AvatarPatTipImageView avatarPatTipImageView, int[] iArr) {
        this.f237777e = avatarPatTipImageView;
        this.f237776d = iArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        int[] iArr = new int[2];
        AvatarPatTipImageView avatarPatTipImageView = this.f237777e;
        View contentView = avatarPatTipImageView.f144093i.getContentView();
        contentView.getLocationOnScreen(iArr);
        View viewFindViewById = contentView.findViewById(R.id.o_p);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.leftMargin = ((this.f237776d[0] + (avatarPatTipImageView.getWidth() / 2)) - iArr[0]) - (viewFindViewById.getWidth() / 2);
        viewFindViewById.setLayoutParams(layoutParams);
    }
}
