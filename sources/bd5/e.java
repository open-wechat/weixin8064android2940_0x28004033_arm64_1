package bd5;

import com.tencent.shadow.core.common.InstalledApk;

/* loaded from: classes11.dex */
public abstract class e {
    private static final String WHITE_LIST_CLASS_NAME = "com.tencent.shadow.dynamic.impl.WhiteList";
    private static final String WHITE_LIST_FIELD_NAME = "sWhiteList";

    public abstract String[] getCustomWhiteList();

    public String[] loadWhiteList(InstalledApk installedApk) {
        return loadWhiteList(installedApk, WHITE_LIST_CLASS_NAME, WHITE_LIST_FIELD_NAME);
    }

    public String[] loadWhiteList(InstalledApk installedApk, String str, String str2) {
        String[] strArr = null;
        try {
            strArr = (String[]) d.a(installedApk, getClass().getClassLoader()).loadClass(str).getDeclaredField(str2).get(null);
        } catch (ClassNotFoundException unused) {
        } catch (IllegalAccessException e16) {
            throw new RuntimeException(e16);
        } catch (NoSuchFieldException e17) {
            throw new RuntimeException(e17);
        }
        if (strArr == null) {
            return getCustomWhiteList();
        }
        String[] customWhiteList = getCustomWhiteList();
        int length = customWhiteList.length;
        int length2 = strArr.length;
        String[] strArr2 = new String[length + length2];
        System.arraycopy(customWhiteList, 0, strArr2, 0, length);
        System.arraycopy(strArr, 0, strArr2, length, length2);
        return strArr2;
    }
}
