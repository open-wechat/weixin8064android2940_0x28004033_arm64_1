package fl3;

import com.tencent.ilink.auth.FaceExtVerifyType;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerSerializeClassDemoUI;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class j5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSerializeClassDemoUI f231400d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(RepairerSerializeClassDemoUI repairerSerializeClassDemoUI) {
        super(0);
        this.f231400d = repairerSerializeClassDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        nl3.a aVar = new nl3.a();
        aVar.p("test1");
        aVar.r(FaceExtVerifyType.kFaceExtVerifyType_WxPay_End_VALUE);
        LinkedList linkedList = new LinkedList();
        nl3.b bVar = new nl3.b();
        bVar.k("itemString1");
        bVar.m(123123);
        linkedList.add(bVar);
        nl3.b bVar2 = new nl3.b();
        bVar2.k("itemString2");
        bVar2.m(12316);
        linkedList.add(bVar2);
        nl3.b bVar3 = new nl3.b();
        bVar3.k("itemString3");
        bVar3.m(12316);
        linkedList.add(bVar3);
        aVar.s(linkedList);
        aVar.o().add("field7String1");
        aVar.o().add("field7String2");
        aVar.o().add("field7String3");
        aVar.o().add("field7String4");
        aVar.k().add(101);
        aVar.k().add(102);
        aVar.k().add(103);
        aVar.m().k("field15String1");
        aVar.m().m(1920938);
        JSONObject json = aVar.toJson();
        aVar.toJson(false);
        String xml = aVar.toXml();
        aVar.toXml(false);
        aVar.toXml(true, "wechat.msg");
        ah0.v.V(new i5(this.f231400d, json, xml));
        return oh5.f0.f319900a;
    }
}
