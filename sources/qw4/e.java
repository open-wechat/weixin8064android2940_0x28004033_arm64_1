package qw4;

import android.widget.Button;
import android.widget.CompoundButton;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class e implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ i f340713a;

    public e(i iVar) {
        this.f340713a = iVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        ((h) compoundButton.getTag()).f340720c = z16;
        i iVar = this.f340713a;
        if (z16) {
            iVar.f340722e++;
        } else {
            iVar.f340722e--;
        }
        Button button = iVar.f340727m;
        if (button != null) {
            button.setText(Math.max(0, iVar.f340722e) == 0 ? R.string.b0x : R.string.yq);
        }
    }
}
