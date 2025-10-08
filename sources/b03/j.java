package b03;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.HashMap;
import org.json.JSONException;
import pp2.m4;

/* loaded from: classes.dex */
public class j implements m4 {

    /* renamed from: a */
    public final /* synthetic */ k f10570a;

    public j(k kVar) {
        this.f10570a = kVar;
    }

    @Override // pp2.m4
    public void a(Object obj) throws JSONException {
        HashMap map = new HashMap();
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue == 1) {
            map.put(StateEvent.Name.MESSAGE, "\u521b\u5efa\u6210\u529f");
            map.put("code", 100);
            map.put("err_msg", "openFinderCreateAcctView:ok");
        } else if (iIntValue == 2) {
            map.put(StateEvent.Name.MESSAGE, "\u7528\u6237\u53d6\u6d88");
            map.put("code", 200);
            map.put("err_msg", "openFinderCreateAcctView:cancel");
        } else if (iIntValue == 3) {
            map.put(StateEvent.Name.MESSAGE, "\u53c2\u6570\u4e3a\u7a7a");
            map.put("code", 300);
            map.put("err_msg", "openFinderCreateAcctView:fail");
        } else if (iIntValue == 4) {
            map.put(StateEvent.Name.MESSAGE, "\u8d26\u53f7\u5df2\u5b58\u5728");
            map.put("code", 301);
            map.put("err_msg", "openFinderCreateAcctView:fail");
        }
        this.f10570a.f134947f.c(map);
    }
}
