package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.MMCreateChatroomUI;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class a1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f11962d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMCreateChatroomUI f11963e;

    public a1(MMCreateChatroomUI mMCreateChatroomUI, LinkedList linkedList) {
        this.f11963e = mMCreateChatroomUI;
        this.f11962d = linkedList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = MMCreateChatroomUI.K;
        MMCreateChatroomUI mMCreateChatroomUI = this.f11963e;
        mMCreateChatroomUI.getClass();
        LinkedList linkedList = this.f11962d;
        nh5.a.g(null, linkedList.size() > 0);
        LinkedList linkedList2 = new LinkedList();
        for (int i18 = 0; i18 < linkedList.size(); i18++) {
            linkedList2.add(3);
        }
        new xp4.d4(mMCreateChatroomUI, new b1(mMCreateChatroomUI)).f(linkedList, linkedList2, null);
    }
}
