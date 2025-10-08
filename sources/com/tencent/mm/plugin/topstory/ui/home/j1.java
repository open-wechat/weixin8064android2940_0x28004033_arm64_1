package com.tencent.mm.plugin.topstory.ui.home;

import android.content.DialogInterface;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class j1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TopStorySettingVisibilityDetailUI f165039d;

    public j1(TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI) {
        this.f165039d = topStorySettingVisibilityDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI = this.f165039d;
        Iterator it = ((ArrayList) topStorySettingVisibilityDetailUI.f164926n).iterator();
        while (it.hasNext()) {
            ((ArrayList) topStorySettingVisibilityDetailUI.f164924i).remove((String) it.next());
        }
        ContactListExpandPreference contactListExpandPreference = topStorySettingVisibilityDetailUI.f164920e;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.Z(topStorySettingVisibilityDetailUI.f164924i);
            topStorySettingVisibilityDetailUI.f164920e.E();
        }
        ((ArrayList) topStorySettingVisibilityDetailUI.f164926n).clear();
        topStorySettingVisibilityDetailUI.O6();
        topStorySettingVisibilityDetailUI.P6();
    }
}
