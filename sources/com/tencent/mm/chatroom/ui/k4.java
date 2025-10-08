package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.base.MMClearEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class k4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CharSequence f61330d;

    /* renamed from: e */
    public final /* synthetic */ TextView f61331e;

    /* renamed from: f */
    public final /* synthetic */ ModRemarkRoomNameUI f61332f;

    public k4(ModRemarkRoomNameUI modRemarkRoomNameUI, CharSequence charSequence, TextView textView) {
        this.f61332f = modRemarkRoomNameUI;
        this.f61330d = charSequence;
        this.f61331e = textView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ModRemarkRoomNameUI modRemarkRoomNameUI = this.f61332f;
        modRemarkRoomNameUI.f60886e.setText(this.f61330d);
        MMClearEditText mMClearEditText = modRemarkRoomNameUI.f60886e;
        mMClearEditText.setSelection(mMClearEditText.getText().length());
        this.f61331e.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
