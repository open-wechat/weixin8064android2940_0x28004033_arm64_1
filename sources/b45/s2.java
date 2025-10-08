package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class s2 implements ln.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12326a;

    public s2(SelectConversationUI selectConversationUI) {
        this.f12326a = selectConversationUI;
    }

    @Override // ln.j
    public void a(int i16, String str, ArrayList arrayList) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "resultCode:%d filePaths:%s", Integer.valueOf(i16), arrayList);
        SelectConversationUI selectConversationUI = this.f12326a;
        if (i16 == -1) {
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("FILEPATHS", arrayList);
            selectConversationUI.setResult(-1, intent);
            selectConversationUI.finish();
            return;
        }
        if (i16 != 1) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("ERRMSG", str);
        selectConversationUI.setResult(1, intent2);
        selectConversationUI.finish();
    }
}
