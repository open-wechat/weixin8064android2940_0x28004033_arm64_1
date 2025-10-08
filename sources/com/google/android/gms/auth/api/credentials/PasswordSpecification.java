package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;

/* loaded from: classes11.dex */
public final class PasswordSpecification extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<PasswordSpecification> CREATOR = new zzm();
    public static final PasswordSpecification zzdg = new zzd().zzd(12, 16).zze("abcdefghijkmnopqrstxyzABCDEFGHJKLMNPQRSTXY3456789").zzd("abcdefghijkmnopqrstxyz", 1).zzd("ABCDEFGHJKLMNPQRSTXY", 1).zzd("3456789", 1).zzj();
    private static final PasswordSpecification zzdh = new zzd().zzd(12, 16).zze("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890").zzd("abcdefghijklmnopqrstuvwxyz", 1).zzd("ABCDEFGHIJKLMNOPQRSTUVWXYZ", 1).zzd("1234567890", 1).zzj();
    private final String zzdi;
    private final List<String> zzdj;
    private final List<Integer> zzdk;
    private final int zzdl;
    private final int zzdm;
    private final int[] zzdn;
    private final Random zzdo;

    public static class zzd {
        private final TreeSet<Character> zzdp = new TreeSet<>();
        private final List<String> zzdj = new ArrayList();
        private final List<Integer> zzdk = new ArrayList();
        private int zzdl = 12;
        private int zzdm = 16;

        public final zzd zzd(int i16, int i17) {
            this.zzdl = 12;
            this.zzdm = 16;
            return this;
        }

        public final zzd zze(String str) {
            this.zzdp.addAll(zzd(str, "allowedChars"));
            return this;
        }

        public final PasswordSpecification zzj() {
            if (this.zzdp.isEmpty()) {
                throw new zze("no allowed characters specified");
            }
            Iterator<Integer> it = this.zzdk.iterator();
            int iIntValue = 0;
            while (it.hasNext()) {
                iIntValue += it.next().intValue();
            }
            if (iIntValue > this.zzdm) {
                throw new zze("required character count cannot be greater than the max password size");
            }
            boolean[] zArr = new boolean[95];
            Iterator<String> it5 = this.zzdj.iterator();
            while (it5.hasNext()) {
                for (char c16 : it5.next().toCharArray()) {
                    int i16 = c16 - ' ';
                    if (zArr[i16]) {
                        StringBuilder sb6 = new StringBuilder(58);
                        sb6.append("character ");
                        sb6.append(c16);
                        sb6.append(" occurs in more than one required character set");
                        throw new zze(sb6.toString());
                    }
                    zArr[i16] = true;
                }
            }
            return new PasswordSpecification(PasswordSpecification.zzd(this.zzdp), this.zzdj, this.zzdk, this.zzdl, this.zzdm);
        }

        public final zzd zzd(String str, int i16) {
            this.zzdj.add(PasswordSpecification.zzd(zzd(str, "requiredChars")));
            this.zzdk.add(1);
            return this;
        }

        private static TreeSet<Character> zzd(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                throw new zze(String.valueOf(str2).concat(" cannot be null or empty"));
            }
            TreeSet<Character> treeSet = new TreeSet<>();
            for (char c16 : str.toCharArray()) {
                if (PasswordSpecification.zze(c16, 32, 126)) {
                    throw new zze(String.valueOf(str2).concat(" must only contain ASCII printable characters"));
                }
                treeSet.add(Character.valueOf(c16));
            }
            return treeSet;
        }
    }

    public static class zze extends Error {
        public zze(String str) {
            super(str);
        }
    }

    public PasswordSpecification(String str, List<String> list, List<Integer> list2, int i16, int i17) {
        this.zzdi = str;
        List<String> listUnmodifiableList = Collections.unmodifiableList(list);
        this.zzdj = listUnmodifiableList;
        this.zzdk = Collections.unmodifiableList(list2);
        this.zzdl = i16;
        this.zzdm = i17;
        int[] iArr = new int[95];
        Arrays.fill(iArr, -1);
        Iterator<String> it = listUnmodifiableList.iterator();
        int i18 = 0;
        while (it.hasNext()) {
            int length = it.next().toCharArray().length;
            for (int i19 = 0; i19 < length; i19++) {
                iArr[r8[i19] - ' '] = i18;
            }
            i18++;
        }
        this.zzdn = iArr;
        this.zzdo = new SecureRandom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzd(Collection<Character> collection) {
        char[] cArr = new char[collection.size()];
        Iterator<Character> it = collection.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            cArr[i16] = it.next().charValue();
            i16++;
        }
        return new String(cArr);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i16) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zzdi, false);
        SafeParcelWriter.writeStringList(parcel, 2, this.zzdj, false);
        SafeParcelWriter.writeIntegerList(parcel, 3, this.zzdk, false);
        SafeParcelWriter.writeInt(parcel, 4, this.zzdl);
        SafeParcelWriter.writeInt(parcel, 5, this.zzdm);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    private static boolean zzd(int i16, int i17, int i18) {
        return i16 < 32 || i16 > 126;
    }

    public static /* synthetic */ boolean zze(int i16, int i17, int i18) {
        return zzd(i16, 32, 126);
    }
}
