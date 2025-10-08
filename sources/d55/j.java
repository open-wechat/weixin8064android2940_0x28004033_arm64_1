package d55;

import com.tencent.mm.ui.widget.cedit.api.MMCustomEditText;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class j implements a {
    public j(MMCustomEditText mMCustomEditText) {
    }

    public void a(Throwable th6, String str, String str2) {
        HashMap map = new HashMap();
        map.put("Content", str);
        map.put("Exception", th6.toString());
        map.put("Stack", th6.getStackTrace());
        ql3.f.INSTANCE.i("CustomEditView", str2, map);
    }
}
