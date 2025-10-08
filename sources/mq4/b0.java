package mq4;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes10.dex */
public class b0 implements i40.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v9 f306255a;

    public b0(v9 v9Var) {
        this.f306255a = v9Var;
    }

    @Override // i40.x
    public void onActivityResult(int i16, int i17, Intent intent) {
        this.f306255a.mmOnActivityResult(i16, i17, intent);
    }
}
