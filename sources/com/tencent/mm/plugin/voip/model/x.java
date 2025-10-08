package com.tencent.mm.plugin.voip.model;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes15.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public int f166869a = 0;

    public byte[] a(byte[] bArr) throws IOException {
        int i16;
        boolean z16;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        g0 g0Var = new g0(byteArrayInputStream, byteArrayOutputStream);
        g0Var.f(8);
        g0Var.f(8);
        g0Var.f(8);
        g0Var.f(8);
        g0Var.f(8);
        int iD = (int) g0Var.d(8, "SPS: profile_idc");
        g0Var.f(8);
        g0Var.d(8, "SPS: level_idc");
        g0Var.h("SPS: seq_parameter_set_id");
        if (iD == 100 || iD == 110 || iD == 122 || iD == 144) {
            if (g0Var.e("SPS: chroma_format_idc") == 3) {
                g0Var.f(1);
            }
            g0Var.h("SPS: bit_depth_luma_minus8");
            g0Var.h("SPS: bit_depth_chroma_minus8");
            g0Var.f(1);
            if (g0Var.b(true)) {
                for (int i17 = 0; i17 < 8; i17++) {
                    if (g0Var.b(true)) {
                        if (i17 < 6) {
                            g0Var.g(16);
                        } else {
                            g0Var.g(64);
                        }
                    }
                }
            }
        }
        g0Var.h("SPS: log2_max_frame_num_minus4");
        int iE = g0Var.e("SPS: pic_order_cnt_type");
        if (iE == 0) {
            g0Var.h("SPS: log2_max_pic_order_cnt_lsb_minus4");
        } else if (iE == 1) {
            g0Var.f(1);
            g0Var.h("SPS: offset_for_non_ref_pic");
            g0Var.h("SPS: offset_for_top_to_bottom_field");
            int iE2 = g0Var.e("SPS: num_ref_frames_in_pic_order_cnt_cycle");
            for (int i18 = 0; i18 < iE2; i18++) {
                g0Var.h("SPS: offsetForRefFrame [" + i18 + "]");
            }
        }
        g0Var.h("SPS: num_ref_frames");
        g0Var.f(1);
        g0Var.h("SPS: pic_width_in_mbs_minus1");
        g0Var.h("SPS: pic_height_in_map_units_minus1");
        if (!g0Var.b(true)) {
            g0Var.f(1);
        }
        g0Var.f(1);
        if (g0Var.b(true)) {
            g0Var.h("SPS: frame_crop_left_offset");
            g0Var.h("SPS: frame_crop_right_offset");
            g0Var.h("SPS: frame_crop_top_offset");
            g0Var.h("SPS: frame_crop_bottom_offset");
        }
        if (g0Var.b(false)) {
            g0Var.i(1);
            if (g0Var.b(true)) {
                if (((int) g0Var.d(8, "VUI: aspect_ratio")) == 255) {
                    g0Var.f(16);
                    g0Var.f(16);
                }
                z16 = true;
            } else {
                z16 = true;
            }
            if (g0Var.b(z16)) {
                g0Var.f(z16 ? 1 : 0);
            }
            if (g0Var.b(z16)) {
                g0Var.f(3);
                g0Var.f(z16 ? 1 : 0);
                if (g0Var.b(z16)) {
                    g0Var.f(8);
                    g0Var.f(8);
                    g0Var.f(8);
                }
            }
            if (g0Var.b(z16)) {
                g0Var.h("VUI chroma_sample_loc_type_top_field");
                g0Var.h("VUI chroma_sample_loc_type_bottom_field");
            }
            if (g0Var.b(z16)) {
                g0Var.f(32);
                g0Var.f(32);
                g0Var.f(z16 ? 1 : 0);
            }
            boolean zB = g0Var.b(z16);
            if (zB) {
                d(g0Var);
            }
            boolean zB2 = g0Var.b(z16);
            if (zB2) {
                d(g0Var);
            }
            if (zB || zB2) {
                g0Var.f(z16 ? 1 : 0);
            }
            g0Var.f(z16 ? 1 : 0);
            if (g0Var.b(false)) {
                g0Var.i(z16 ? 1 : 0);
                g0Var.b(z16);
                g0Var.h("VUI max_bytes_per_pic_denom");
                g0Var.h("VUI max_bits_per_mb_denom");
                g0Var.h("VUI log2_max_mv_length_horizontal");
                g0Var.h("VUI log2_max_mv_length_vertical");
                g0Var.h("VUI num_reorder_frames");
                i16 = 1;
                g0Var.l(1, "VUI: max_dec_frame_buffering");
            } else {
                g0Var.i(z16 ? 1 : 0);
                g0Var.i(z16 ? 1 : 0);
                g0Var.l(0, "VUI: max_bytes_per_pic_denom");
                g0Var.l(0, "VUI: max_bits_per_mb_denom");
                g0Var.l(10, "VUI: log2_max_mv_length_horizontal");
                g0Var.l(10, "VUI: log2_max_mv_length_vertical");
                g0Var.l(0, "VUI: num_reorder_frames");
                g0Var.l(z16 ? 1 : 0, "VUI: max_dec_frame_buffering");
                i16 = z16;
            }
        } else {
            i16 = 1;
            g0Var.i(1);
            g0Var.i(0);
            g0Var.i(0);
            g0Var.i(0);
            g0Var.i(0);
            g0Var.i(0);
            g0Var.i(0);
            g0Var.i(0);
            g0Var.i(0);
            g0Var.i(1);
            g0Var.i(1);
            g0Var.l(0, "VUI: max_bytes_per_pic_denom");
            g0Var.l(0, "VUI: max_bits_per_mb_denom");
            g0Var.l(10, "VUI: log2_max_mv_length_horizontal");
            g0Var.l(10, "VUI: log2_max_mv_length_vertical");
            g0Var.l(0, "VUI: num_reorder_frames");
            g0Var.l(1, "VUI: max_dec_frame_buffering");
        }
        g0Var.i(i16);
        g0Var.k(0L, 8 - g0Var.f166452g);
        for (int i19 = g0Var.f166452g; i19 < 8; i19++) {
            g0Var.f166451f[i19] = 0;
        }
        g0Var.f166452g = 0;
        g0Var.j();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        String str = "";
        for (byte b16 : byteArray) {
            String hexString = Integer.toHexString(b16 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            str = str + " " + hexString;
        }
        return byteArray;
    }

    public boolean b(byte[] bArr) throws IOException {
        g0 g0Var = new g0(new ByteArrayInputStream(bArr));
        g0Var.f(8);
        g0Var.f(8);
        g0Var.f(8);
        g0Var.f(8);
        g0Var.f(8);
        int iD = (int) g0Var.d(8, "SPS: profile_idc");
        if (iD == 66) {
            this.f166869a |= 1;
        } else {
            g0Var.f(8);
            g0Var.d(8, "SPS: level_idc");
            g0Var.h("SPS: seq_parameter_set_id");
            if (iD == 100 || iD == 110 || iD == 122 || iD == 144) {
                if (g0Var.e("SPS: chroma_format_idc") == 3) {
                    g0Var.f(1);
                }
                g0Var.h("SPS: bit_depth_luma_minus8");
                g0Var.h("SPS: bit_depth_chroma_minus8");
                g0Var.f(1);
                if (g0Var.b(true)) {
                    for (int i16 = 0; i16 < 8; i16++) {
                        if (g0Var.b(true)) {
                            if (i16 < 6) {
                                g0Var.g(16);
                            } else {
                                g0Var.g(64);
                            }
                        }
                    }
                }
            }
            g0Var.h("SPS: log2_max_frame_num_minus4");
            int iE = g0Var.e("SPS: pic_order_cnt_type");
            if (iE == 0) {
                g0Var.h("SPS: log2_max_pic_order_cnt_lsb_minus4");
            } else if (iE == 1) {
                g0Var.f(1);
                g0Var.h("SPS: offset_for_non_ref_pic");
                g0Var.h("SPS: offset_for_top_to_bottom_field");
                int iE2 = g0Var.e("SPS: num_ref_frames_in_pic_order_cnt_cycle");
                for (int i17 = 0; i17 < iE2; i17++) {
                    g0Var.h("SPS: offsetForRefFrame [" + i17 + "]");
                }
            }
            if (g0Var.e("SPS: num_ref_frames") >= 2) {
                this.f166869a |= 2;
            }
            g0Var.f(1);
            g0Var.h("SPS: pic_width_in_mbs_minus1");
            g0Var.h("SPS: pic_height_in_map_units_minus1");
            if (!g0Var.b(true)) {
                g0Var.f(1);
            }
            g0Var.f(1);
            if (g0Var.b(true)) {
                g0Var.h("SPS: frame_crop_left_offset");
                g0Var.h("SPS: frame_crop_right_offset");
                g0Var.h("SPS: frame_crop_top_offset");
                g0Var.h("SPS: frame_crop_bottom_offset");
            }
            if (g0Var.b(true)) {
                if (g0Var.b(true) && ((int) g0Var.d(8, "VUI: aspect_ratio")) == 255) {
                    g0Var.f(16);
                    g0Var.f(16);
                }
                if (g0Var.b(true)) {
                    g0Var.f(1);
                }
                if (g0Var.b(true)) {
                    g0Var.f(3);
                    g0Var.f(1);
                    if (g0Var.b(true)) {
                        g0Var.f(8);
                        g0Var.f(8);
                        g0Var.f(8);
                    }
                }
                if (g0Var.b(true)) {
                    g0Var.h("VUI chroma_sample_loc_type_top_field");
                    g0Var.h("VUI chroma_sample_loc_type_bottom_field");
                }
                if (g0Var.b(true)) {
                    g0Var.f(32);
                    g0Var.f(32);
                    g0Var.f(1);
                }
                boolean zB = g0Var.b(true);
                if (zB) {
                    d(g0Var);
                }
                boolean zB2 = g0Var.b(true);
                if (zB2) {
                    d(g0Var);
                }
                if (zB || zB2) {
                    g0Var.f(1);
                }
                g0Var.f(1);
                if (g0Var.b(true)) {
                    g0Var.b(true);
                    g0Var.h("VUI max_bytes_per_pic_denom");
                    g0Var.h("VUI max_bits_per_mb_denom");
                    g0Var.h("VUI log2_max_mv_length_horizontal");
                    g0Var.h("VUI log2_max_mv_length_vertical");
                    int iE3 = g0Var.e("VUI num_reorder_frames");
                    g0Var.e("VUI: max_dec_frame_buffering");
                    if (iE3 != 0) {
                        this.f166869a |= 4;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean c(byte[] bArr) throws IOException {
        g0 g0Var = new g0(new ByteArrayInputStream(bArr));
        g0Var.f(8);
        g0Var.f(8);
        g0Var.f(8);
        g0Var.f(8);
        g0Var.f(8);
        g0Var.h("Slice: first_mb_in_slice");
        int iE = g0Var.e("Slice: slice_type");
        if (iE != 1 && iE != 6) {
            return false;
        }
        this.f166869a |= 8;
        return true;
    }

    public final void d(g0 g0Var) throws IOException {
        int iE = g0Var.e("SPS: cpb_cnt_minus1");
        g0Var.f(4);
        g0Var.f(4);
        for (int i16 = 0; i16 <= iE; i16++) {
            g0Var.h("HRD: bit_rate_value_minus1");
            g0Var.h("HRD: cpb_size_value_minus1");
            g0Var.f(1);
        }
        g0Var.f(5);
        g0Var.f(5);
        g0Var.f(5);
        g0Var.f(5);
    }
}
