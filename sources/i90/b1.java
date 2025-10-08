package i90;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.feature.setting.api.SettingsTranslateLanguageRequest;

/* loaded from: classes7.dex */
public class b1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new SettingsTranslateLanguageRequest(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SettingsTranslateLanguageRequest[i16];
    }
}
