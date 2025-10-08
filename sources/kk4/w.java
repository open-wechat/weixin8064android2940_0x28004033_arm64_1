package kk4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.webview.ui.tools.game.GameSettingParams;

/* loaded from: classes6.dex */
public class w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new GameSettingParams(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameSettingParams[i16];
    }
}
