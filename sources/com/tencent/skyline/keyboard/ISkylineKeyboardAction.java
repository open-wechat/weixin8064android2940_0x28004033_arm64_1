package com.tencent.skyline.keyboard;

import kotlin.Metadata;
import m51.e;
import m51.v;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&J\b\u0010\u0007\u001a\u00020\u0005H&\u00a8\u0006\b\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/skyline/keyboard/ISkylineKeyboardAction;", "", "", "type", "params", "Loh5/f0;", v.NAME, e.NAME, "skyline_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public interface ISkylineKeyboardAction {
    void hideKeyboard();

    void showKeyboard(String str, String str2);
}
