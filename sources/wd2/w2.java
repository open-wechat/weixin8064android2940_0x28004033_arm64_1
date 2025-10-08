package wd2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f391135d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(AppCompatActivity appCompatActivity) {
        super(0);
        this.f391135d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) this.f391135d.findViewById(R.id.fkl);
        mMSwitchBtn.setCheck(true);
        return mMSwitchBtn;
    }
}
