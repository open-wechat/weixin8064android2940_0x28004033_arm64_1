package gc5;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static int f237295a = 6;

    /* renamed from: b, reason: collision with root package name */
    public static final List f237296b;

    /* renamed from: c, reason: collision with root package name */
    public static final List f237297c;

    static {
        ArrayList arrayList = new ArrayList();
        f237296b = arrayList;
        arrayList.add("weixin://wxpay/");
        arrayList.add("wxp://");
        arrayList.add("https://wx.tenpay.com/");
        arrayList.add("https://" + w9.a(R.string.fye) + "/");
        arrayList.add("https://" + w9.a(R.string.fxv) + "/");
        arrayList.add("https://payapp.wechatpay.cn/");
        f237297c = new ArrayList();
    }
}
