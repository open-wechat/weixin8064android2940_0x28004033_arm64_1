package do1;

import android.app.Activity;
import android.content.Intent;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.plugin.choosemsgfile.ui.ChooseMsgFileListUI;
import com.tencent.mm.plugin.choosemsgfile.ui.ChooseMsgFileUI;
import com.tencent.mm.plugin.choosemsgfile.ui.q;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.MMFragmentActivity;
import i40.z;
import java.util.function.Consumer;
import ln.j;
import ln.k;
import oq4.l;

@cv4.b
/* loaded from: classes13.dex */
public class d extends w implements k {
    public void aa(MMFragmentActivity mMFragmentActivity, String str, String str2, int i16, String str3, j jVar, Consumer consumer) {
        if ("file".equals(str2)) {
            int i17 = ChooseMsgFileListUI.f90185r;
            Intent intent = new Intent(mMFragmentActivity, (Class<?>) ChooseMsgFileListUI.class);
            intent.putExtra("USERNAME", str);
            intent.putExtra("COUNT", i16);
            intent.putExtra("EXTENSION", str3);
            if (consumer != null) {
                consumer.accept(intent);
            }
            mMFragmentActivity.setMMOnFragmentActivityResult(new com.tencent.mm.plugin.choosemsgfile.ui.f(jVar));
            mMFragmentActivity.startActivityForResult(intent, ln.a.f298806a);
            return;
        }
        int i18 = ChooseMsgFileUI.f90211z;
        Intent intent2 = new Intent(mMFragmentActivity, (Class<?>) ChooseMsgFileUI.class);
        intent2.putExtra("USERNAME", str);
        intent2.putExtra("TYPE", str2);
        intent2.putExtra("COUNT", i16);
        intent2.putExtra("EXTENSION", str3);
        if (consumer != null) {
            consumer.accept(intent2);
        }
        mMFragmentActivity.setMMOnFragmentActivityResult(new q(jVar));
        mMFragmentActivity.startActivityForResult(intent2, ln.a.f298806a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void da(Activity activity, String str, int i16, String str2, j jVar) {
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("scene_from", 11);
        intent.putExtra("Select_Conv_ui_title", activity.getString(R.string.b7h));
        intent.putExtra("KChooseMsgFileType", str);
        intent.putExtra("KChooseMsgFileCount", i16);
        intent.putExtra("KChooseMsgFileExtension", str2);
        intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.f34704df);
        intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.f34702dd);
        a aVar = new a(this, jVar);
        if (activity instanceof MMActivity) {
            ((MMActivity) activity).mmSetOnActivityResultCallback(aVar);
        } else if (activity instanceof MMFragmentActivity) {
            ((MMFragmentActivity) activity).setMMOnFragmentActivityResult(new b(this, aVar));
        } else if (activity instanceof z) {
            ((z) activity).U2(new c(this, aVar));
        }
        l.v(activity, ".ui.transmit.SelectConversationUI", intent, ln.a.f298806a);
    }
}
