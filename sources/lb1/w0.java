package lb1;

import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import org.json.JSONException;
import wq4.wf6;

/* loaded from: classes8.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f297294d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f297295e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f297296f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f297297g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f297298h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f297299i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b1 f297300m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(String str, String str2, String str3, String str4, String str5, String str6, b1 b1Var) {
        super(1);
        this.f297294d = str;
        this.f297295e = str2;
        this.f297296f = str3;
        this.f297297g = str4;
        this.f297298h = str5;
        this.f297299i = str6;
        this.f297300m = b1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        wf6 wf6Var = (wf6) obj;
        StringBuilder sb6 = new StringBuilder("updateUserPhone success:");
        sb6.append(wf6Var != null);
        com.tencent.mm.sdk.platformtools.m2.j("PhoneNumberAddLogic", sb6.toString(), null);
        if (wf6Var != null) {
            o0 o0Var = o0.f297233a;
            String str = this.f297294d;
            String showMobile = this.f297295e;
            kotlin.jvm.internal.o.f(showMobile, "$showMobile");
            String encryptedData = this.f297296f;
            kotlin.jvm.internal.o.f(encryptedData, "$encryptedData");
            String iv5 = this.f297297g;
            kotlin.jvm.internal.o.f(iv5, "$iv");
            o0Var.a(new PhoneItem(str, showMobile, encryptedData, iv5, this.f297298h, false, false, false, true, this.f297299i, 224, null));
            this.f297300m.f297091c.invoke();
        }
        return oh5.f0.f319900a;
    }
}
